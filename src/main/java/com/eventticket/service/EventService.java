package com.eventticket.service;

import com.eventticket.model.Event;
import com.eventticket.util.FileUtil;
import com.eventticket.util.MergeSortUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * EventService — handles business logic for event (show) management.
 * Uses MergeSortUtil for sorting events.
 */
public class EventService {

    /**
     * Returns all events, sorted by date (ascending).
     */
    public List<Event> getAllEventsSortedByDate() throws IOException {
        List<Event> events = FileUtil.readAllEvents();
        if (events.size() > 1) {
            MergeSortUtil.mergeSortByDate(events, 0, events.size() - 1);
        }
        return events;
    }

    /**
     * Returns all active events sorted by popularity (most booked first).
     */
    public List<Event> getAllEventsSortedByPopularity() throws IOException {
        List<Event> events = FileUtil.readAllEvents().stream()
                .filter(Event::isActive)
                .collect(Collectors.toList());
        if (events.size() > 1) {
            MergeSortUtil.mergeSortByPopularity(events, 0, events.size() - 1);
        }
        return events;
    }

    /**
     * Returns active upcoming events sorted by date.
     */
    public List<Event> getUpcomingEvents() throws IOException {
        LocalDate today = LocalDate.now();
        List<Event> events = FileUtil.readAllEvents().stream()
                .filter(e -> e.isActive() && !e.getEventDate().isBefore(today))
                .collect(Collectors.toList());
        if (events.size() > 1) {
            MergeSortUtil.mergeSortByDate(events, 0, events.size() - 1);
        }
        return events;
    }

    /**
     * Returns all events (for admin management).
     */
    public List<Event> getAllEvents() throws IOException {
        return FileUtil.readAllEvents();
    }

    /**
     * Finds an event by ID.
     */
    public Event getEventById(String eventId) throws IOException {
        return FileUtil.findEventById(eventId);
    }

    /**
     * Filters events by genre.
     */
    public List<Event> getEventsByGenre(String genre) throws IOException {
        List<Event> all = getUpcomingEvents();
        if (genre == null || genre.equalsIgnoreCase("ALL")) return all;
        return all.stream()
                .filter(e -> e.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    /**
     * Searches events by name keyword.
     */
    public List<Event> searchEvents(String keyword) throws IOException {
        if (keyword == null || keyword.trim().isEmpty()) return getUpcomingEvents();
        String q = keyword.toLowerCase().trim();
        return getUpcomingEvents().stream()
                .filter(e -> e.getName().toLowerCase().contains(q)
                        || e.getVenue().toLowerCase().contains(q)
                        || e.getGenre().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    /**
     * Creates a new event (admin use).
     */
    public String createEvent(String name, String description, String genre,
                               String venue, LocalDate eventDate, String eventTime,
                               double ticketPrice, int totalSeats, String imageUrl) throws IOException {
        if (name == null || name.trim().isEmpty()) return "Event name is required.";
        if (eventDate == null || eventDate.isBefore(LocalDate.now())) return "Event date must be in the future.";
        if (totalSeats <= 0) return "Total seats must be positive.";
        if (ticketPrice < 0) return "Ticket price cannot be negative.";

        String eventId = FileUtil.generateEventId();
        String img = (imageUrl == null || imageUrl.trim().isEmpty()) ? getDefaultImage(genre) : imageUrl.trim();
        Event event = new Event(eventId, name.trim(), description, genre, venue,
                eventDate, eventTime, ticketPrice, totalSeats, 0, img, "ACTIVE");
        FileUtil.writeEvent(event);
        return null;
    }

    /**
     * Updates an existing event (admin use).
     */
    public String updateEvent(String eventId, String name, String description, String genre,
                               String venue, LocalDate eventDate, String eventTime,
                               double ticketPrice, int totalSeats, String imageUrl,
                               String status) throws IOException {
        Event event = FileUtil.findEventById(eventId);
        if (event == null) return "Event not found.";

        event.setName(name);
        event.setDescription(description);
        event.setGenre(genre);
        event.setVenue(venue);
        event.setEventDate(eventDate);
        event.setEventTime(eventTime);
        event.setTicketPrice(ticketPrice);
        if (totalSeats >= event.getBookedSeats()) event.setTotalSeats(totalSeats);
        if (imageUrl != null && !imageUrl.trim().isEmpty()) event.setImageUrl(imageUrl.trim());
        event.setStatus(status);
        FileUtil.updateEvent(event);
        return null;
    }

    /**
     * Deletes an event (admin use).
     */
    public void deleteEvent(String eventId) throws IOException {
        FileUtil.deleteEvent(eventId);
    }

    /**
     * Returns all available genre options.
     */
    public List<String> getAllGenres() {
        List<String> genres = new ArrayList<>();
        genres.add("Music");
        genres.add("Sports");
        genres.add("Theater");
        genres.add("Comedy");
        genres.add("Festival");
        genres.add("Conference");
        genres.add("Exhibition");
        genres.add("Other");
        return genres;
    }

    private String getDefaultImage(String genre) {
        if (genre == null) return "event-default.jpg";
        return switch (genre.toLowerCase()) {
            case "music" -> "event-music.jpg";
            case "sports" -> "event-sports.jpg";
            case "theater" -> "event-theater.jpg";
            case "comedy" -> "event-comedy.jpg";
            case "festival" -> "event-festival.jpg";
            default -> "event-default.jpg";
        };
    }
}
