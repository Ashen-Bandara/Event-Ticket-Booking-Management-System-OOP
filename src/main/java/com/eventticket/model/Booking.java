package com.eventticket.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Booking class — represents a ticket booking made by a customer.
 * Responsibilities: Create booking, cancel booking, view details, send confirmation.
 * CRC: Collaborates with Customer, Event (Show), SeatManagement, Payment classes.
 */
public class Booking {

    private String bookingId;
    private String customerId;
    private String eventId;
    private String seatNumber;
    private int quantity;
    private double totalAmount;
    private String status;              // CONFIRMED, CANCELLED, PENDING
    private LocalDateTime bookingTime;
    private String paymentStatus;       // PAID, REFUNDED, PENDING
    private String paymentReference;    // Mock payment ref (academic)

    private static final DateTimeFormatter DT_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Booking() {}

    public Booking(String bookingId, String customerId, String eventId,
                   String seatNumber, int quantity, double totalAmount,
                   String status, LocalDateTime bookingTime,
                   String paymentStatus, String paymentReference) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.eventId = eventId;
        this.seatNumber = seatNumber;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = status;
        this.bookingTime = bookingTime;
        this.paymentStatus = paymentStatus;
        this.paymentReference = paymentReference;
    }

    // ── File serialization ────────────────────────────────────────────────
    public String toFileString() {
        return bookingId + "|" + customerId + "|" + eventId + "|"
                + seatNumber + "|" + quantity + "|" + totalAmount + "|"
                + status + "|" + bookingTime.format(DT_FORMAT) + "|"
                + paymentStatus + "|" + paymentReference;
    }

    public static Booking fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 10) return null;
        return new Booking(
                parts[0], parts[1], parts[2], parts[3],
                Integer.parseInt(parts[4]),
                Double.parseDouble(parts[5]),
                parts[6],
                LocalDateTime.parse(parts[7], DT_FORMAT),
                parts[8], parts[9]
        );
    }

    // ── Business logic ────────────────────────────────────────────────────
    public boolean isConfirmed() {
        return "CONFIRMED".equalsIgnoreCase(status);
    }

    public boolean isCancelled() {
        return "CANCELLED".equalsIgnoreCase(status);
    }

    public String getFormattedBookingTime() {
        return bookingTime != null
                ? bookingTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm"))
                : "";
    }

    /**
     * Generates a simple ticket/booking reference number for display.
     */
    public String getTicketReference() {
        return "TKT-" + bookingId.substring(Math.max(0, bookingId.length() - 6)).toUpperCase();
    }

    // ── Getters & Setters ─────────────────────────────────────────────────
    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getPaymentReference() { return paymentReference; }
    public void setPaymentReference(String paymentReference) { this.paymentReference = paymentReference; }
}
