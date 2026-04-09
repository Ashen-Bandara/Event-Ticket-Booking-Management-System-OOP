package com.eventticket.servlet;

import com.eventticket.model.*;
import com.eventticket.service.*;
import com.eventticket.util.FileUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * BookingServlet — handles booking creation, cancellation, and history.
 * URL pattern: /booking/*
 */
public class BookingServlet extends HttpServlet {

    private final BookingService bookingService = new BookingService();
    private final EventService   eventService   = new EventService();

    @Override
    public void init() throws ServletException {
        String dataPath = getServletContext().getRealPath("/") + "data/";
        FileUtil.setDataDirectory(dataPath);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isLoggedIn(req)) { resp.sendRedirect(req.getContextPath() + "/auth/login"); return; }

        String action = req.getPathInfo();
        if (action == null) action = "/history";

        switch (action) {
            case "/book"      -> handleBookForm(req, resp);
            case "/history"   -> handleHistory(req, resp);
            case "/detail"    -> handleDetail(req, resp);
            case "/ticket"    -> handleTicketView(req, resp);
            default           -> handleHistory(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isLoggedIn(req)) { resp.sendRedirect(req.getContextPath() + "/auth/login"); return; }

        String action = req.getPathInfo();
        if (action == null) action = "/";

        switch (action) {
            case "/book"   -> handleCreateBooking(req, resp);
            case "/cancel" -> handleCancelBooking(req, resp);
            default        -> resp.sendRedirect(req.getContextPath() + "/booking/history");
        }
    }

    private void handleBookForm(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String eventId = req.getParameter("eventId");
        Event event = eventService.getEventById(eventId);
        if (event == null || !event.isActive() || !event.hasAvailableSeats()) {
            resp.sendRedirect(req.getContextPath() + "/events/list");
            return;
        }
        req.setAttribute("event", event);
        req.getRequestDispatcher("/WEB-INF/views/book.jsp").forward(req, resp);
    }

    private void handleCreateBooking(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String customerId     = (String) req.getSession().getAttribute("customerId");
        String eventId        = req.getParameter("eventId");
        String paymentMethod  = req.getParameter("paymentMethod");
        int quantity;
        try {
            quantity = Integer.parseInt(req.getParameter("quantity"));
        } catch (NumberFormatException e) {
            quantity = 1;
        }

        try {
            String error = bookingService.createBooking(customerId, eventId, quantity, paymentMethod);
            if (error == null) {
                // Get latest booking for confirmation
                List<Booking> bookings = bookingService.getCustomerBookings(customerId);
                Booking latest = bookings.isEmpty() ? null : bookings.get(bookings.size() - 1);
                Event event = eventService.getEventById(eventId);
                req.setAttribute("booking", latest);
                req.setAttribute("event", event);
                req.getRequestDispatcher("/WEB-INF/views/booking-confirmation.jsp").forward(req, resp);
            } else {
                Event event = eventService.getEventById(eventId);
                req.setAttribute("event", event);
                req.setAttribute("error", error);
                req.getRequestDispatcher("/WEB-INF/views/book.jsp").forward(req, resp);
            }
        } catch (IOException e) {
            req.setAttribute("error", "Booking failed. Please try again.");
            resp.sendRedirect(req.getContextPath() + "/events/list");
        }
    }

    private void handleHistory(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String customerId = (String) req.getSession().getAttribute("customerId");
        List<Booking> bookings = bookingService.getCustomerBookings(customerId);

        // Enrich bookings with event data
        List<Object[]> enriched = new ArrayList<>();
        for (Booking b : bookings) {
            Event e = eventService.getEventById(b.getEventId());
            enriched.add(new Object[]{b, e});
        }
        req.setAttribute("bookings", enriched);
        req.getRequestDispatcher("/WEB-INF/views/booking-history.jsp").forward(req, resp);
    }

    private void handleDetail(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String bookingId  = req.getParameter("id");
        String customerId = (String) req.getSession().getAttribute("customerId");
        Booking booking   = bookingService.getBookingById(bookingId);

        if (booking == null || !booking.getCustomerId().equals(customerId)) {
            resp.sendRedirect(req.getContextPath() + "/booking/history");
            return;
        }
        Event event = eventService.getEventById(booking.getEventId());
        req.setAttribute("booking", booking);
        req.setAttribute("event", event);
        req.getRequestDispatcher("/WEB-INF/views/booking-detail.jsp").forward(req, resp);
    }

    private void handleTicketView(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String customerId = (String) req.getSession().getAttribute("customerId");
        List<Ticket> tickets = bookingService.getCustomerTickets(customerId);
        List<Object[]> enriched = new ArrayList<>();
        for (Ticket t : tickets) {
            Event e = eventService.getEventById(t.getEventId());
            Booking b = bookingService.getBookingById(t.getBookingId());
            enriched.add(new Object[]{t, e, b});
        }
        req.setAttribute("tickets", enriched);
        req.getRequestDispatcher("/WEB-INF/views/my-tickets.jsp").forward(req, resp);
    }

    private void handleCancelBooking(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String bookingId  = req.getParameter("bookingId");
        String customerId = (String) req.getSession().getAttribute("customerId");

        String error = bookingService.cancelBooking(bookingId, customerId);
        if (error != null) {
            req.setAttribute("error", error);
        } else {
            req.setAttribute("success", "Booking cancelled successfully. Refund will be processed.");
        }
        handleHistory(req, resp);
    }

    private boolean isLoggedIn(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session != null && session.getAttribute("customerId") != null;
    }
}
