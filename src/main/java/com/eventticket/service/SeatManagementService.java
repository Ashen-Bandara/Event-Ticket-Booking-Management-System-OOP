package com.eventticket.service;

import com.eventticket.model.Booking;
import com.eventticket.util.FileUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * SeatManagementService — manages seat allocation and availability.
 * CRC Responsibilities: Check availability, allocate seat, update seat status.
 * Collaborates with: Event (Show) class, Booking class.
 */
public class SeatManagementService {

    /**
     * Checks how many seats are available for an event.
     */
    public int getAvailableSeats(String eventId) throws IOException {
        var event = FileUtil.findEventById(eventId);
        if (event == null) return 0;
        return event.getAvailableSeats();
    }

    /**
     * Allocates seats for a booking and returns a seat number string.
     * For simplicity, generates sequential seat labels (e.g., "A1-A3").
     */
    public String allocateSeat(String eventId, int quantity) throws IOException {
        var event = FileUtil.findEventById(eventId);
        if (event == null) return "N/A";

        int nextSeat = event.getBookedSeats() + 1;
        if (quantity == 1) {
            return formatSeatLabel(nextSeat);
        } else {
            return formatSeatLabel(nextSeat) + "-" + formatSeatLabel(nextSeat + quantity - 1);
        }
    }

    /**
     * Formats a seat number into row-column label (e.g., 1 → A1, 20 → A20, 21 → B1).
     */
    private String formatSeatLabel(int seatNumber) {
        int seatsPerRow = 20;
        int row = (seatNumber - 1) / seatsPerRow;
        int col = (seatNumber - 1) % seatsPerRow + 1;
        char rowLabel = (char) ('A' + row);
        return String.valueOf(rowLabel) + col;
    }

    /**
     * Returns a list of already-booked seat labels for an event.
     */
    public List<String> getBookedSeats(String eventId) throws IOException {
        List<String> booked = new ArrayList<>();
        for (Booking b : FileUtil.readAllBookings()) {
            if (b.getEventId().equals(eventId) && b.isConfirmed()) {
                booked.add(b.getSeatNumber());
            }
        }
        return booked;
    }

    /**
     * Validates that the requested quantity does not exceed available seats.
     */
    public boolean isSeatAvailable(String eventId, int quantity) throws IOException {
        return getAvailableSeats(eventId) >= quantity;
    }
}
