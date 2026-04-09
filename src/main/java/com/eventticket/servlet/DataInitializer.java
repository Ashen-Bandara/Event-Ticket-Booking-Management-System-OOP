package com.eventticket.servlet;

import com.eventticket.model.*;
import com.eventticket.util.FileUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * DataInitializer — populates sample data on first run.
 * Only runs if data files are empty.
 */
public class DataInitializer {

    private static boolean initialized = false;

    public static synchronized void initializeSampleData() {
        if (initialized) return;
        initialized = true;

        try {
            // Only initialize if no data exists
            List<Customer> customers = FileUtil.readAllCustomers();
            if (!customers.isEmpty()) return;

            // ── Sample Admin ──────────────────────────────────────────────
            Customer admin = new Customer("C0001", "Admin", "User",
                    "admin@eventticket.com", "admin123",
                    "0771234567", "Event Center, Colombo", "admin");
            FileUtil.writeCustomer(admin);

            // ── Sample Customers ──────────────────────────────────────────
            Customer c1 = new Customer("C0002", "Kasun", "Perera",
                    "kasun@gmail.com", "kasun123",
                    "0712345678", "123 Galle Road, Colombo 03", "customer");
            Customer c2 = new Customer("C0003", "Nimali", "Silva",
                    "nimali@gmail.com", "nimali123",
                    "0723456789", "45 Kandy Road, Kandy", "customer");
            Customer c3 = new Customer("C0004", "Dinesh", "Fernando",
                    "dinesh@gmail.com", "dinesh123",
                    "0734567890", "78 Gampaha Road, Gampaha", "customer");
            FileUtil.writeCustomer(c1);
            FileUtil.writeCustomer(c2);
            FileUtil.writeCustomer(c3);

            // ── Sample Events ─────────────────────────────────────────────
            Event e1 = new Event("E0001", "Colombo Music Festival 2025",
                    "A grand celebration of music featuring top local and international artists. Experience live performances across multiple stages with food and entertainment.",
                    "Music", "Nelum Pokuna Amphitheatre, Colombo",
                    LocalDate.now().plusDays(15), "06:00 PM",
                    2500.00, 500, 125, "music", "ACTIVE");

            Event e2 = new Event("E0002", "Sri Lanka vs Australia T20",
                    "An exciting T20 cricket match between Sri Lanka and Australia. Come support the national team in this high-stakes international encounter.",
                    "Sports", "R. Premadasa Stadium, Colombo",
                    LocalDate.now().plusDays(7), "02:00 PM",
                    1500.00, 800, 640, "sports", "ACTIVE");

            Event e3 = new Event("E0003", "Stand-Up Comedy Night",
                    "A hilarious evening with Sri Lanka's top comedians. Get ready for a night of laughter and entertainment you won't forget!",
                    "Comedy", "Lionel Wendt Theatre, Colombo",
                    LocalDate.now().plusDays(21), "07:30 PM",
                    1200.00, 200, 60, "comedy", "ACTIVE");

            Event e4 = new Event("E0004", "Tech Summit 2025",
                    "A premier technology conference bringing together industry leaders, innovators, and developers from across South Asia.",
                    "Conference", "BMICH, Colombo",
                    LocalDate.now().plusDays(30), "09:00 AM",
                    3500.00, 300, 180, "conference", "ACTIVE");

            Event e5 = new Event("E0005", "Cultural Dance Festival",
                    "Celebrate Sri Lankan heritage through traditional dance performances by renowned local artists and dance academies.",
                    "Theater", "Elphinstone Theatre, Colombo",
                    LocalDate.now().plusDays(10), "05:00 PM",
                    800.00, 400, 95, "theater", "ACTIVE");

            Event e6 = new Event("E0006", "Kandy Esala Perahera",
                    "The grandest cultural festival in Sri Lanka. Witness the magnificent elephant procession and traditional dancers in the heart of Kandy.",
                    "Festival", "Kandy City Centre, Kandy",
                    LocalDate.now().plusDays(45), "07:00 PM",
                    500.00, 1000, 300, "festival", "ACTIVE");

            Event e7 = new Event("E0007", "Jazz & Blues Evening",
                    "An intimate evening of world-class jazz and blues performances featuring international artists and local legends.",
                    "Music", "Galle Face Hotel, Colombo",
                    LocalDate.now().plusDays(14), "08:00 PM",
                    3000.00, 150, 45, "music", "ACTIVE");

            Event e8 = new Event("E0008", "Badminton Championship Finals",
                    "Watch the best badminton players in Sri Lanka compete for the national championship title.",
                    "Sports", "Sugathadasa Indoor Stadium, Colombo",
                    LocalDate.now().plusDays(5), "03:00 PM",
                    600.00, 600, 350, "sports", "ACTIVE");

            FileUtil.writeEvent(e1);
            FileUtil.writeEvent(e2);
            FileUtil.writeEvent(e3);
            FileUtil.writeEvent(e4);
            FileUtil.writeEvent(e5);
            FileUtil.writeEvent(e6);
            FileUtil.writeEvent(e7);
            FileUtil.writeEvent(e8);

            System.out.println("[DataInitializer] Sample data loaded successfully.");

        } catch (IOException e) {
            System.err.println("[DataInitializer] Failed to load sample data: " + e.getMessage());
        }
    }
}
