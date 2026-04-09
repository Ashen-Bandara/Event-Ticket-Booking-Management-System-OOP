package com.eventticket.servlet;

import com.eventticket.model.*;
import com.eventticket.service.*;
import com.eventticket.util.FileUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * AdminServlet — handles admin dashboard, event management, and user management.
 * URL pattern: /admin/*
 */
public class AdminServlet extends HttpServlet {

    private final EventService    eventService    = new EventService();
    private final CustomerService customerService = new CustomerService();
    private final BookingService  bookingService  = new BookingService();

    @Override
    public void init() throws ServletException {
        String dataPath = getServletContext().getRealPath("/") + "data/";
        FileUtil.setDataDirectory(dataPath);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/auth/login"); return; }

        String action = req.getPathInfo();
        if (action == null) action = "/dashboard";

        switch (action) {
            case "/dashboard"       -> handleDashboard(req, resp);
            case "/events"          -> handleEventList(req, resp);
            case "/events/add"      -> handleAddEventForm(req, resp);
            case "/events/edit"     -> handleEditEventForm(req, resp);
            case "/events/delete"   -> handleDeleteEvent(req, resp);
            case "/customers"       -> handleCustomerList(req, resp);
            case "/customers/delete"-> handleDeleteCustomer(req, resp);
            case "/bookings"        -> handleBookingList(req, resp);
            default                 -> handleDashboard(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/auth/login"); return; }

        String action = req.getPathInfo();
        if (action == null) action = "/dashboard";

        switch (action) {
            case "/events/add"  -> handleCreateEvent(req, resp);
            case "/events/edit" -> handleUpdateEvent(req, resp);
            default             -> handleDashboard(req, resp);
        }
    }

    // ── Dashboard ─────────────────────────────────────────────────────────
    private void handleDashboard(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        List<Event>    events    = eventService.getAllEvents();
        List<Customer> customers = customerService.getAllCustomers();
        List<Booking>  bookings  = bookingService.getAllBookings();

        long totalEvents      = events.size();
        long activeEvents     = events.stream().filter(Event::isActive).count();
        long totalCustomers   = customers.stream().filter(c -> !c.isAdmin()).count();
        long totalBookings    = bookings.size();
        long confirmedBookings = bookings.stream().filter(Booking::isConfirmed).count();
        double totalRevenue   = bookings.stream()
                .filter(Booking::isConfirmed)
                .mapToDouble(Booking::getTotalAmount).sum();

        req.setAttribute("totalEvents",      totalEvents);
        req.setAttribute("activeEvents",     activeEvents);
        req.setAttribute("totalCustomers",   totalCustomers);
        req.setAttribute("totalBookings",    totalBookings);
        req.setAttribute("confirmedBookings",confirmedBookings);
        req.setAttribute("totalRevenue",     totalRevenue);
        req.setAttribute("recentBookings",   bookings.subList(Math.max(0, bookings.size()-5), bookings.size()));
        req.setAttribute("events",           events.subList(0, Math.min(5, events.size())));

        req.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(req, resp);
    }

    // ── Event Management ──────────────────────────────────────────────────
    private void handleEventList(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        req.setAttribute("events", eventService.getAllEvents());
        req.getRequestDispatcher("/WEB-INF/views/admin/events.jsp").forward(req, resp);
    }

    private void handleAddEventForm(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        req.setAttribute("genres", eventService.getAllGenres());
        req.getRequestDispatcher("/WEB-INF/views/admin/event-form.jsp").forward(req, resp);
    }

    private void handleCreateEvent(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        try {
            String name        = req.getParameter("name");
            String description = req.getParameter("description");
            String genre       = req.getParameter("genre");
            String venue       = req.getParameter("venue");
            String dateStr     = req.getParameter("eventDate");
            String time        = req.getParameter("eventTime");
            double price       = Double.parseDouble(req.getParameter("ticketPrice"));
            int    seats       = Integer.parseInt(req.getParameter("totalSeats"));
            String imageUrl    = req.getParameter("imageUrl");
            LocalDate date     = LocalDate.parse(dateStr);

            String error = eventService.createEvent(name, description, genre, venue, date, time, price, seats, imageUrl);
            if (error == null) {
                req.setAttribute("success", "Event created successfully!");
            } else {
                req.setAttribute("error", error);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Invalid input: " + e.getMessage());
        }
        req.setAttribute("genres", eventService.getAllGenres());
        req.getRequestDispatcher("/WEB-INF/views/admin/event-form.jsp").forward(req, resp);
    }

    private void handleEditEventForm(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String eventId = req.getParameter("id");
        Event event    = eventService.getEventById(eventId);
        req.setAttribute("event",  event);
        req.setAttribute("genres", eventService.getAllGenres());
        req.getRequestDispatcher("/WEB-INF/views/admin/event-form.jsp").forward(req, resp);
    }

    private void handleUpdateEvent(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        try {
            String eventId     = req.getParameter("eventId");
            String name        = req.getParameter("name");
            String description = req.getParameter("description");
            String genre       = req.getParameter("genre");
            String venue       = req.getParameter("venue");
            LocalDate date     = LocalDate.parse(req.getParameter("eventDate"));
            String time        = req.getParameter("eventTime");
            double price       = Double.parseDouble(req.getParameter("ticketPrice"));
            int    seats       = Integer.parseInt(req.getParameter("totalSeats"));
            String imageUrl    = req.getParameter("imageUrl");
            String status      = req.getParameter("status");

            String error = eventService.updateEvent(eventId, name, description, genre,
                    venue, date, time, price, seats, imageUrl, status);

            if (error == null) {
                req.setAttribute("success", "Event updated successfully!");
            } else {
                req.setAttribute("error", error);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Invalid input: " + e.getMessage());
        }
        handleEventList(req, resp);
    }

    private void handleDeleteEvent(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String eventId = req.getParameter("id");
        eventService.deleteEvent(eventId);
        resp.sendRedirect(req.getContextPath() + "/admin/events");
    }

    // ── Customer Management ───────────────────────────────────────────────
    private void handleCustomerList(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String query = req.getParameter("q");
        List<Customer> customers = customerService.searchCustomers(query);
        req.setAttribute("customers", customers);
        req.setAttribute("searchQuery", query);
        req.getRequestDispatcher("/WEB-INF/views/admin/customers.jsp").forward(req, resp);
    }

    private void handleDeleteCustomer(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String customerId = req.getParameter("id");
        customerService.deleteCustomer(customerId);
        resp.sendRedirect(req.getContextPath() + "/admin/customers");
    }

    // ── Booking Management ────────────────────────────────────────────────
    private void handleBookingList(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        List<Booking> bookings = bookingService.getAllBookings();
        req.setAttribute("bookings", bookings);
        req.getRequestDispatcher("/WEB-INF/views/admin/bookings.jsp").forward(req, resp);
    }

    private boolean isAdmin(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session == null) return false;
        Object isAdmin = session.getAttribute("isAdmin");
        return Boolean.TRUE.equals(isAdmin);
    }
}
