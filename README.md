# 🎟️ Event Ticket Booking Management System

A full-stack Java web application for managing event ticket bookings, built as part of the **SE1020 — Object Oriented Programming** module.

---

## 📌 Project Overview

This system allows customers to browse events, book tickets, and manage their bookings. An admin panel provides full CRUD management of events, customers, and bookings.

---

## ✨ Features

### 👤 Customer Portal
- Register & login with authentication
- Browse events with filtering by genre and sorting (by date / popularity)
- Search events by name, venue, genre
- Book tickets with simulated payment (mock — academic only)
- View and cancel bookings
- View generated tickets with QR code references
- Update profile

### 🛠️ Admin Panel
- Dashboard with live stats (events, customers, bookings, revenue)
- Full event CRUD: Create, Read, Update, Delete
- Customer management with search
- All bookings overview

---

## 🏗️ Tech Stack

| Layer        | Technology                                   |
|--------------|----------------------------------------------|
| Backend      | Java 17, Jakarta Servlets, JSP               |
| Frontend     | HTML5, CSS3, JavaScript                      |
| Data Storage | File I/O (text files — no database)          |
| Build Tool   | Maven                                        |
| Server       | Apache Tomcat 10+                            |

---

## 📐 OOP Concepts Applied

| Concept         | Where Used                                                      |
|-----------------|-----------------------------------------------------------------|
| **Encapsulation** | All model classes (Customer, Event, Booking, Ticket, Payment) |
| **Inheritance** | All servlets extend `HttpServlet`                               |
| **Polymorphism** | `Event` implements `Comparable<Event>` for merge sort          |
| **Abstraction** | Service layer abstracts file I/O from servlet logic             |

---

## 🗂️ Data Structures (from CRC Cards)

### ArrayQueue (FIFO)
```
Used in: BookingService
Purpose: Ensures bookings are processed in the exact order received (first-come, first-served)
Operations: Insert O(1), Remove O(1), PeekFront O(1), isEmpty O(1), isFull O(1)
```

### Merge Sort
```
Used in: EventService → MergeSortUtil
Purpose: Sorts event listings by Date (ascending) or Popularity (descending)
Time Complexity: O(n log n)
```

---

## 🗂️ Project Structure

```
EventTicketSystem/
├── pom.xml
└── src/main/
    ├── java/com/eventticket/
    │   ├── model/           ← Customer, Event, Booking, Ticket, Payment
    │   ├── service/         ← CustomerService, EventService, BookingService, SeatManagementService
    │   ├── servlet/         ← AuthServlet, EventServlet, BookingServlet, AdminServlet
    │   └── util/            ← ArrayQueue, MergeSortUtil, FileUtil
    └── webapp/
        ├── WEB-INF/
        │   ├── web.xml
        │   └── views/       ← JSP pages (customer + admin)
        ├── css/style.css
        └── data/            ← .txt data files (auto-created on first run)
```

---

## ⚙️ Setup & Running

### Prerequisites
- Java 17+
- Maven 3.8+
- Apache Tomcat 10+ (Jakarta EE 9+)
- IntelliJ IDEA (recommended)

### Run in IntelliJ IDEA

1. Open IntelliJ → **File → Open** → select `EventTicketSystem/`
2. IntelliJ detects it as a Maven project — click **Load Maven Project**
3. Go to **Run → Edit Configurations** → Add **Tomcat Server (Local)**
4. Set **Deployment**: `EventTicketSystem:war exploded`
5. Set **Application context**: `/`
6. Click **Run** ▶️

The app starts at **http://localhost:8080**

### First Run
Sample data is auto-loaded on first startup (events, admin + 3 customers).

---

## 👥 Demo Credentials

| Role     | Email                      | Password   |
|----------|----------------------------|------------|
| Admin    | admin@eventticket.com      | admin123   |
| Customer | kasun@gmail.com            | kasun123   |
| Customer | nimali@gmail.com           | nimali123  |
| Customer | dinesh@gmail.com           | dinesh123  |

---

## 📁 Data Files

All data is stored as pipe-delimited text files in `webapp/data/`:

| File           | Format                                                |
|----------------|-------------------------------------------------------|
| customers.txt  | `id|firstName|lastName|email|password|phone|address|role` |
| events.txt     | `id|name|desc|genre|venue|date|time|price|total|booked|img|status` |
| bookings.txt   | `id|customerId|eventId|seat|qty|total|status|dateTime|payStatus|payRef` |
| tickets.txt    | `id|bookingId|eventId|customerId|seat|qrCode|status` |
| payments.txt   | `id|bookingId|customerId|amount|method|status|dateTime|transRef` |

---

## 🔄 Order Lifecycle

```
Customer browses events (sorted by MergeSort)
      ↓
Customer selects event → Book tickets form
      ↓
Booking added to ArrayQueue (FIFO)
      ↓
Queue processes booking → writes to bookings.txt
      ↓
Mock payment processed → written to payments.txt
      ↓
Ticket generated → written to tickets.txt
      ↓
Customer sees confirmation page
```

---

## ⚠️ Academic Notice

- Passwords stored as plain text (for simplicity — academic only)
- Payment is completely simulated — no real transaction occurs
- File I/O used instead of a database as per assignment requirements

---

## 📄 License

Academic project — SE1020 OOP Module. For portfolio and demonstration purposes.
