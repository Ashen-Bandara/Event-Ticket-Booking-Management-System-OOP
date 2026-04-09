package com.eventticket.model;

/**
 * Ticket class — represents a generated ticket for a confirmed booking.
 * Responsibilities: Generate QR code reference, display ticket details.
 * CRC: Collaborates with Show (Event) and Booking classes.
 */
public class Ticket {

    private String ticketId;
    private String bookingId;
    private String eventId;
    private String customerId;
    private String seatNumber;
    private String qrCode;          // Mock QR code string (academic)
    private String status;          // VALID, USED, CANCELLED

    public Ticket() {}

    public Ticket(String ticketId, String bookingId, String eventId,
                  String customerId, String seatNumber, String status) {
        this.ticketId = ticketId;
        this.bookingId = bookingId;
        this.eventId = eventId;
        this.customerId = customerId;
        this.seatNumber = seatNumber;
        this.status = status;
        this.qrCode = generateQRCode();
    }

    // ── File serialization ────────────────────────────────────────────────
    public String toFileString() {
        return ticketId + "|" + bookingId + "|" + eventId + "|"
                + customerId + "|" + seatNumber + "|" + qrCode + "|" + status;
    }

    public static Ticket fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 7) return null;
        Ticket t = new Ticket();
        t.ticketId = parts[0];
        t.bookingId = parts[1];
        t.eventId = parts[2];
        t.customerId = parts[3];
        t.seatNumber = parts[4];
        t.qrCode = parts[5];
        t.status = parts[6];
        return t;
    }

    // ── Business logic ────────────────────────────────────────────────────
    /**
     * Generates a mock QR code string for display purposes (academic use).
     * In a real system this would generate an actual QR code image.
     */
    private String generateQRCode() {
        return "QR-" + bookingId + "-" + seatNumber + "-" + System.currentTimeMillis();
    }

    /**
     * Returns a formatted display code for the ticket.
     */
    public String getDisplayCode() {
        return "TKT-" + ticketId.substring(Math.max(0, ticketId.length() - 8)).toUpperCase();
    }

    public boolean isValid() {
        return "VALID".equalsIgnoreCase(status);
    }

    // ── Getters & Setters ─────────────────────────────────────────────────
    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public String getQrCode() { return qrCode; }
    public void setQrCode(String qrCode) { this.qrCode = qrCode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
