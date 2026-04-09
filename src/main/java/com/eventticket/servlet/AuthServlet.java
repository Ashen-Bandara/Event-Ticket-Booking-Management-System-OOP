package com.eventticket.servlet;

import com.eventticket.model.Customer;
import com.eventticket.service.CustomerService;
import com.eventticket.util.FileUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

/**
 * AuthServlet — handles user registration, login, logout, and profile updates.
 * URL pattern: /auth/*
 */
public class AuthServlet extends HttpServlet {

    private final CustomerService customerService = new CustomerService();

    @Override
    public void init() throws ServletException {
        // Set data directory relative to application context
        String dataPath = getServletContext().getRealPath("/") + "data/";
        FileUtil.setDataDirectory(dataPath);
        DataInitializer.initializeSampleData();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getPathInfo();
        if (action == null) action = "/";

        switch (action) {
            case "/login"    -> req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            case "/register" -> req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            case "/logout"   -> handleLogout(req, resp);
            case "/profile"  -> handleProfile(req, resp);
            default          -> resp.sendRedirect(req.getContextPath() + "/");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getPathInfo();
        if (action == null) action = "/";

        switch (action) {
            case "/login"    -> handleLogin(req, resp);
            case "/register" -> handleRegister(req, resp);
            case "/profile"  -> handleUpdateProfile(req, resp);
            default          -> resp.sendRedirect(req.getContextPath() + "/");
        }
    }

    private void handleLogin(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String email    = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Customer customer = customerService.login(email, password);
            if (customer != null) {
                HttpSession session = req.getSession(true);
                session.setAttribute("customer", customer);
                session.setAttribute("customerId", customer.getCustomerId());
                session.setAttribute("customerName", customer.getFullName());
                session.setAttribute("customerInitial", String.valueOf(customer.getFirstName().charAt(0)));
                session.setAttribute("isAdmin", customer.isAdmin());

                if (customer.isAdmin()) {
                    resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
                } else {
                    resp.sendRedirect(req.getContextPath() + "/events/list");
                }
            } else {
                req.setAttribute("error", "Invalid email or password.");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            }
        } catch (IOException e) {
            req.setAttribute("error", "System error. Please try again.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String firstName = req.getParameter("firstName");
        String lastName  = req.getParameter("lastName");
        String email     = req.getParameter("email");
        String password  = req.getParameter("password");
        String phone     = req.getParameter("phone");
        String address   = req.getParameter("address");

        try {
            String error = customerService.registerCustomer(firstName, lastName, email, password, phone, address);
            if (error == null) {
                req.setAttribute("success", "Registration successful! Please log in.");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            } else {
                req.setAttribute("error", error);
                req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            }
        } catch (IOException e) {
            req.setAttribute("error", "Registration failed. Please try again.");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }

    private void handleLogout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) session.invalidate();
        resp.sendRedirect(req.getContextPath() + "/");
    }

    private void handleProfile(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("customerId") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login");
            return;
        }
        String customerId = (String) session.getAttribute("customerId");
        Customer customer = customerService.getCustomerById(customerId);
        req.setAttribute("customer", customer);
        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    private void handleUpdateProfile(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        if (session == null) { resp.sendRedirect(req.getContextPath() + "/auth/login"); return; }

        String customerId   = (String) session.getAttribute("customerId");
        String firstName    = req.getParameter("firstName");
        String lastName     = req.getParameter("lastName");
        String phone        = req.getParameter("phone");
        String address      = req.getParameter("address");
        String newPassword  = req.getParameter("newPassword");

        String error = customerService.updateCustomer(customerId, firstName, lastName, phone, address, newPassword);
        if (error == null) {
            // Refresh session name
            Customer updated = customerService.getCustomerById(customerId);
            session.setAttribute("customer", updated);
            session.setAttribute("customerName", updated.getFullName());
            session.setAttribute("customerInitial", String.valueOf(updated.getFirstName().charAt(0)));
            req.setAttribute("success", "Profile updated successfully.");
        } else {
            req.setAttribute("error", error);
        }
        handleProfile(req, resp);
    }
}
