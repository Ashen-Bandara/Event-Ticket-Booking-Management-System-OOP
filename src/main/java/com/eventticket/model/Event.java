package com.eventticket.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Event (Show) class — represents an event available for booking.
 * Responsibilities: Display details, filter by genre, display available seats.
 * CRC: Collaborates with SeatManagement class.
 * Implements Comparable for merge sort by date.
 */
public class Event implements Comparable<Event> {

    private String eventId;
    private String name;
    private String description;
    private String genre;           // Music, Sports, Theater, Comedy, Festival, Conference
    private String venue;
    private LocalDate eventDate;
    private String eventTime;
    private double ticketPrice;
    private int totalSeats;
    private int bookedSeats;
    private String imageUrl;        // for UI display
    private String status;          // ACTIVE, CANCELLED, COMPLETED

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Event() {}

    public Event(String eventId, String name, String description, String genre,
                 String venue, LocalDate eventDate, String eventTime,
                 double ticketPrice, int totalSeats, int bookedSeats,
                 String imageUrl, String status) {
        this.eventId = eventId;
        this.name = name;
        this.description = description;
        this.genre = genre;
        this.venue = venue;
        this.eventDate = eventDate;
        this.eventTime = eventTime;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
        this.bookedSeats = bookedSeats;
        this.imageUrl = imageUrl;
        this.status = status;
    }

    // ── File serialization ────────────────────────────────────────────────
    public String toFileString() {
        return eventId + "|" + name + "|" + description + "|" + genre + "|"
                + venue + "|" + eventDate.format(DATE_FORMAT) + "|" + eventTime + "|"
                + ticketPrice + "|" + totalSeats + "|" + bookedSeats + "|"
                + imageUrl + "|" + status;
    }

    public static Event fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 12) return null;
        return new Event(
                parts[0], parts[1], parts[2], parts[3], parts[4],
                LocalDate.parse(parts[5], DATE_FORMAT),
                parts[6],
                Double.parseDouble(parts[7]),
                Integer.parseInt(parts[8]),
                Integer.parseInt(parts[9]),
                parts[10], parts[11]
        );
    }

    // ── Business logic ────────────────────────────────────────────────────
    public int getAvailableSeats() {
        return totalSeats - bookedSeats;
    }

    public boolean hasAvailableSeats() {
        return getAvailableSeats() > 0;
    }

    /**
     * Popularity metric: ratio of booked seats to total.
     */
    public double getPopularityScore() {
        if (totalSeats == 0) return 0;
        return (double) bookedSeats / totalSeats;
    }

    /**
     * Compare by popularity (descending — higher popularity first).
     */
    public int compareByPopularity(Event other) {
        return Double.compare(other.getPopularityScore(), this.getPopularityScore());
    }

    /**
     * Compare by date (ascending — earlier dates first).
     * Used by Comparable for merge sort.
     */
    @Override
    public int compareTo(Event other) {
        return this.eventDate.compareTo(other.eventDate);
    }

    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(status);
    }

    public String getFormattedDate() {
        return eventDate != null ? eventDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy")) : "";
    }

    public String getOccupancyPercentage() {
        if (totalSeats == 0) return "0";
        return String.format("%.0f", (double) bookedSeats / totalSeats * 100);
    }

    // ── Getters & Setters ─────────────────────────────────────────────────
    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }

    public String getEventTime() { return eventTime; }
    public void setEventTime(String eventTime) { this.eventTime = eventTime; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getBookedSeats() { return bookedSeats; }
    public void setBookedSeats(int bookedSeats) { this.bookedSeats = bookedSeats; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
