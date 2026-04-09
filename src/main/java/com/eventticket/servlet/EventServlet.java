package com.eventticket.servlet;

import com.eventticket.model.Event;
import com.eventticket.service.EventService;
import com.eventticket.util.FileUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * EventServlet — handles event listing, detail view, search, and sorting.
 * URL pattern: /events/*
 */
public class EventServlet extends HttpServlet {

    private final EventService eventService = new EventService();

    @Override
    public void init() throws ServletException {
        String dataPath = getServletContext().getRealPath("/") + "data/";
        FileUtil.setDataDirectory(dataPath);
        DataInitializer.initializeSampleData();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getPathInfo();
        if (action == null) action = "/list";

        switch (action) {
            case "/list"     -> handleList(req, resp);
            case "/detail"   -> handleDetail(req, resp);
            case "/search"   -> handleSearch(req, resp);
            default          -> handleList(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }

    private void handleList(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String sort  = req.getParameter("sort");
        String genre = req.getParameter("genre");

        List<Event> events;
        try {
            if ("popularity".equalsIgnoreCase(sort)) {
                events = eventService.getAllEventsSortedByPopularity();
            } else if (genre != null && !genre.equalsIgnoreCase("ALL") && !genre.isEmpty()) {
                events = eventService.getEventsByGenre(genre);
            } else {
                events = eventService.getUpcomingEvents();
            }
        } catch (IOException e) {
            events = List.of();
        }

        req.setAttribute("events", events);
        req.setAttribute("genres", eventService.getAllGenres());
        req.setAttribute("selectedGenre", genre);
        req.setAttribute("selectedSort", sort);
        req.getRequestDispatcher("/WEB-INF/views/events.jsp").forward(req, resp);
    }

    private void handleDetail(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String eventId = req.getParameter("id");
        if (eventId == null || eventId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/events/list");
            return;
        }
        Event event = eventService.getEventById(eventId);
        if (event == null) {
            req.setAttribute("error", "Event not found.");
            req.getRequestDispatcher("/WEB-INF/views/events.jsp").forward(req, resp);
            return;
        }
        req.setAttribute("event", event);
        req.getRequestDispatcher("/WEB-INF/views/event-detail.jsp").forward(req, resp);
    }

    private void handleSearch(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String keyword = req.getParameter("q");
        List<Event> events;
        try {
            events = eventService.searchEvents(keyword);
        } catch (IOException e) {
            events = List.of();
        }
        req.setAttribute("events", events);
        req.setAttribute("searchQuery", keyword);
        req.setAttribute("genres", eventService.getAllGenres());
        req.getRequestDispatcher("/WEB-INF/views/events.jsp").forward(req, resp);
    }
}
