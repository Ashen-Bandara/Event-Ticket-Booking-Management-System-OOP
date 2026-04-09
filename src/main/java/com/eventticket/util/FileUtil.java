package com.eventticket.util;

import com.eventticket.model.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * FileUtil — Handles all file read/write operations for data persistence.
 * All data is stored in plain text files with pipe-delimited format.
 *
 * Data files:
 *   - customers.txt   — user accounts
 *   - events.txt      — event listings
 *   - bookings.txt    — booking records
 *   - tickets.txt     — generated tickets
 *   - payments.txt    — payment records
 */
public class FileUtil {

    // ── Data directory (set at runtime by servlet context) ────────────────
    private static String DATA_DIR = System.getProperty("user.home") + "/eventticket_data/";

    public static void setDataDirectory(String path) {
        DATA_DIR = path.endsWith(File.separator) ? path : path + File.separator;
        createDataDirectory();
    }

    private static void createDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private static String getFilePath(String filename) {
        return DATA_DIR + filename;
    }

    // ── Generic read/write helpers ────────────────────────────────────────

    private static List<String> readLines(String filename) throws IOException {
        Path path = Paths.get(getFilePath(filename));
        if (!Files.exists(path)) return new ArrayList<>();
        return Files.readAllLines(path);
    }

    private static void writeLines(String filename, List<String> lines) throws IOException {
        createDataDirectory();
        Files.write(Paths.get(getFilePath(filename)), lines,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    private static void appendLine(String filename, String line) throws IOException {
        createDataDirectory();
        Path path = Paths.get(getFilePath(filename));
        try (BufferedWriter writer = Files.newBufferedWriter(path,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(line);
            writer.newLine();
        }
    }

    // ── Customer CRUD ─────────────────────────────────────────────────────

    public static List<Customer> readAllCustomers() throws IOException {
        List<Customer> customers = new ArrayList<>();
        for (String line : readLines("customers.txt")) {
            if (!line.trim().isEmpty()) {
                Customer c = Customer.fromFileString(line.trim());
                if (c != null) customers.add(c);
            }
        }
        return customers;
    }

    public static void writeCustomer(Customer customer) throws IOException {
        appendLine("customers.txt", customer.toFileString());
    }

    public static void updateCustomer(Customer updated) throws IOException {
        List<Customer> all = readAllCustomers();
        List<String> lines = new ArrayList<>();
        for (Customer c : all) {
            if (c.getCustomerId().equals(updated.getCustomerId())) {
                lines.add(updated.toFileString());
            } else {
                lines.add(c.toFileString());
            }
        }
        writeLines("customers.txt", lines);
    }

    public static void deleteCustomer(String customerId) throws IOException {
        List<Customer> all = readAllCustomers();
        List<String> lines = new ArrayList<>();
        for (Customer c : all) {
            if (!c.getCustomerId().equals(customerId)) {
                lines.add(c.toFileString());
            }
        }
        writeLines("customers.txt", lines);
    }

    public static Customer findCustomerByEmail(String email) throws IOException {
        for (Customer c : readAllCustomers()) {
            if (c.getEmail().equalsIgnoreCase(email)) return c;
        }
        return null;
    }

    public static Customer findCustomerById(String id) throws IOException {
        for (Customer c : readAllCustomers()) {
            if (c.getCustomerId().equals(id)) return c;
        }
        return null;
    }

    // ── Event CRUD ────────────────────────────────────────────────────────

    public static List<Event> readAllEvents() throws IOException {
        List<Event> events = new ArrayList<>();
        for (String line : readLines("events.txt")) {
            if (!line.trim().isEmpty()) {
                Event e = Event.fromFileString(line.trim());
                if (e != null) events.add(e);
            }
        }
        return events;
    }

    public static void writeEvent(Event event) throws IOException {
        appendLine("events.txt", event.toFileString());
    }

    public static void updateEvent(Event updated) throws IOException {
        List<Event> all = readAllEvents();
        List<String> lines = new ArrayList<>();
        for (Event e : all) {
            if (e.getEventId().equals(updated.getEventId())) {
                lines.add(updated.toFileString());
            } else {
                lines.add(e.toFileString());
            }
        }
        writeLines("events.txt", lines);
    }

    public static void deleteEvent(String eventId) throws IOException {
        List<Event> all = readAllEvents();
        List<String> lines = new ArrayList<>();
        for (Event e : all) {
            if (!e.getEventId().equals(eventId)) {
                lines.add(e.toFileString());
            }
        }
        writeLines("events.txt", lines);
    }

    public static Event findEventById(String id) throws IOException {
        for (Event e : readAllEvents()) {
            if (e.getEventId().equals(id)) return e;
        }
        return null;
    }

    // ── Booking CRUD ──────────────────────────────────────────────────────

    public static List<Booking> readAllBookings() throws IOException {
        List<Booking> bookings = new ArrayList<>();
        for (String line : readLines("bookings.txt")) {
            if (!line.trim().isEmpty()) {
                Booking b = Booking.fromFileString(line.trim());
                if (b != null) bookings.add(b);
            }
        }
        return bookings;
    }

    public static void writeBooking(Booking booking) throws IOException {
        appendLine("bookings.txt", booking.toFileString());
    }

    public static void updateBooking(Booking updated) throws IOException {
        List<Booking> all = readAllBookings();
        List<String> lines = new ArrayList<>();
        for (Booking b : all) {
            if (b.getBookingId().equals(updated.getBookingId())) {
                lines.add(updated.toFileString());
            } else {
                lines.add(b.toFileString());
            }
        }
        writeLines("bookings.txt", lines);
    }

    public static List<Booking> findBookingsByCustomer(String customerId) throws IOException {
        List<Booking> result = new ArrayList<>();
        for (Booking b : readAllBookings()) {
            if (b.getCustomerId().equals(customerId)) result.add(b);
        }
        return result;
    }

    public static Booking findBookingById(String bookingId) throws IOException {
        for (Booking b : readAllBookings()) {
            if (b.getBookingId().equals(bookingId)) return b;
        }
        return null;
    }

    // ── Payment CRUD ──────────────────────────────────────────────────────

    public static void writePayment(Payment payment) throws IOException {
        appendLine("payments.txt", payment.toFileString());
    }

    public static List<Payment> readAllPayments() throws IOException {
        List<Payment> payments = new ArrayList<>();
        for (String line : readLines("payments.txt")) {
            if (!line.trim().isEmpty()) {
                Payment p = Payment.fromFileString(line.trim());
                if (p != null) payments.add(p);
            }
        }
        return payments;
    }

    public static Payment findPaymentByBookingId(String bookingId) throws IOException {
        for (Payment p : readAllPayments()) {
            if (p.getBookingId().equals(bookingId)) return p;
        }
        return null;
    }

    // ── Ticket CRUD ───────────────────────────────────────────────────────

    public static void writeTicket(Ticket ticket) throws IOException {
        appendLine("tickets.txt", ticket.toFileString());
    }

    public static List<Ticket> findTicketsByCustomer(String customerId) throws IOException {
        List<Ticket> result = new ArrayList<>();
        for (String line : readLines("tickets.txt")) {
            if (!line.trim().isEmpty()) {
                Ticket t = Ticket.fromFileString(line.trim());
                if (t != null && t.getCustomerId().equals(customerId)) result.add(t);
            }
        }
        return result;
    }

    public static void updateTicket(Ticket updated) throws IOException {
        List<String> allLines = readLines("tickets.txt");
        List<String> newLines = new ArrayList<>();
        for (String line : allLines) {
            if (!line.trim().isEmpty()) {
                Ticket t = Ticket.fromFileString(line.trim());
                if (t != null && t.getTicketId().equals(updated.getTicketId())) {
                    newLines.add(updated.toFileString());
                } else {
                    newLines.add(line);
                }
            }
        }
        writeLines("tickets.txt", newLines);
    }

    // ── ID Generators ─────────────────────────────────────────────────────

    public static String generateCustomerId() throws IOException {
        int count = readAllCustomers().size() + 1;
        return "C" + String.format("%04d", count);
    }

    public static String generateEventId() throws IOException {
        int count = readAllEvents().size() + 1;
        return "E" + String.format("%04d", count);
    }

    public static String generateBookingId() throws IOException {
        int count = readAllBookings().size() + 1;
        return "B" + String.format("%06d", count);
    }

    public static String generateTicketId() {
        return "T" + System.currentTimeMillis();
    }
}
