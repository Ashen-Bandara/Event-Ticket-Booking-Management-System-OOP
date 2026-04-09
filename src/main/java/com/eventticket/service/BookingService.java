package com.eventticket.service;

import com.eventticket.model.*;
import com.eventticket.util.ArrayQueue;
import com.eventticket.util.FileUtil;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * BookingService — handles business logic for booking management.
 * Uses ArrayQueue (FIFO) to process bookings in order received.
 * Collaborates with: CustomerService, EventService, SeatManagement, Payment.
 */
public class BookingService {

    // ── ArrayQueue: queues bookings for processing in FIFO order ──────────
    private final ArrayQueue<Booking> bookingQueue = new ArrayQueue<>(500);

    private final SeatManagementService seatService = new SeatManagementService();

    /**
     * Creates a new booking and adds it to the processing queue.
     * Returns error message or null on success.
     */
    public String createBooking(String customerId, String eventId,
                                 int quantity, String paymentMethod) throws IOException {
        // Load event
        Event event = FileUtil.findEventById(eventId);
        if (event == null) return "Event not found.";
        if (!event.isActive()) return "This event is no longer available.";
        if (!event.hasAvailableSeats()) return "Sorry, this event is sold out.";
        if (event.getAvailableSeats() < quantity) {
            return "Only " + event.getAvailableSeats() + " seats available.";
        }

        // Generate IDs
        String bookingId = FileUtil.generateBookingId();
        String seatNumber = seatService.allocateSeat(eventId, quantity);

        // Calculate total
        double totalAmount = event.getTicketPrice() * quantity;

        // Process mock payment
        Payment payment = Payment.processMockPayment(bookingId, customerId, totalAmount, paymentMethod);
        if (!payment.isSuccessful()) return "Payment failed. Please try again.";

        // Create booking
        Booking booking = new Booking(
                bookingId, customerId, eventId, seatNumber,
                quantity, totalAmount, "CONFIRMED",
                LocalDateTime.now(), "PAID", payment.getTransactionRef()
        );

        // Add to queue for processing
        addBookingToQueue(booking);

        // Process the queue (write to file)
        processBookings();

        // Save payment
        FileUtil.writePayment(payment);

        // Update event seat count
        event.setBookedSeats(event.getBookedSeats() + quantity);
        FileUtil.updateEvent(event);

        // Generate ticket
        generateTicket(booking);

        return null; // null = success
    }

    /**
     * Adds a booking to the queue.
     * Queue ensures FIFO processing — first come, first served.
     */
    public void addBookingToQueue(Booking booking) {
        bookingQueue.Insert(booking);
    }

    /**
     * Processes all bookings in the queue — writes each to file.
     * Uses the ArrayQueue Remove() method.
     */
    public void processBookings() throws IOException {
        while (!bookingQueue.isEmpty()) {
            Booking booking = bookingQueue.Remove();
            FileUtil.writeBooking(booking);
        }
    }

    /**
     * Cancels a booking and processes refund.
     */
    public String cancelBooking(String bookingId, String customerId) throws IOException {
        Booking booking = FileUtil.findBookingById(bookingId);
        if (booking == null) return "Booking not found.";
        if (!booking.getCustomerId().equals(customerId)) return "Unauthorized.";
        if (booking.isCancelled()) return "Booking is already cancelled.";

        // Update booking status
        booking.setStatus("CANCELLED");
        booking.setPaymentStatus("REFUNDED");
        FileUtil.updateBooking(booking);

        // Free up seat
        Event event = FileUtil.findEventById(booking.getEventId());
        if (event != null) {
            event.setBookedSeats(Math.max(0, event.getBookedSeats() - booking.getQuantity()));
            FileUtil.updateEvent(event);
        }

        return null; // null = success
    }

    /**
     * Returns all bookings for a customer with event details.
     */
    public List<Booking> getCustomerBookings(String customerId) throws IOException {
        return FileUtil.findBookingsByCustomer(customerId);
    }

    /**
     * Returns all bookings (admin use).
     */
    public List<Booking> getAllBookings() throws IOException {
        return FileUtil.readAllBookings();
    }

    /**
     * Returns a booking by ID.
     */
    public Booking getBookingById(String bookingId) throws IOException {
        return FileUtil.findBookingById(bookingId);
    }

    /**
     * Generates a ticket for a confirmed booking.
     */
    private void generateTicket(Booking booking) throws IOException {
        String ticketId = FileUtil.generateTicketId();
        Ticket ticket = new Ticket(ticketId, booking.getBookingId(),
                booking.getEventId(), booking.getCustomerId(),
                booking.getSeatNumber(), "VALID");
        FileUtil.writeTicket(ticket);
    }

    /**
     * Returns all tickets for a customer.
     */
    public List<Ticket> getCustomerTickets(String customerId) throws IOException {
        return FileUtil.findTicketsByCustomer(customerId);
    }
}
