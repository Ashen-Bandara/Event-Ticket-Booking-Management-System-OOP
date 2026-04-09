package com.eventticket.model;

/**
 * Customer class — represents a registered user of the system.
 * Responsibilities: Register, authenticate, update profile, view booking history.
 * CRC: Collaborates with Booking class for history display.
 */
public class Customer {
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;    // stored as plain text (academic project)
    private String phone;
    private String address;
    private String role;        // "customer" or "admin"

    public Customer() {}

    public Customer(String customerId, String firstName, String lastName,
                    String email, String password, String phone, String address, String role) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.role = role;
    }

    // ── File serialization / deserialization ──────────────────────────────
    /**
     * Converts this customer to a pipe-delimited string for file storage.
     */
    public String toFileString() {
        return customerId + "|" + firstName + "|" + lastName + "|" + email + "|"
                + password + "|" + phone + "|" + address + "|" + role;
    }

    /**
     * Creates a Customer from a pipe-delimited file line.
     */
    public static Customer fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 8) return null;
        return new Customer(parts[0], parts[1], parts[2], parts[3],
                parts[4], parts[5], parts[6], parts[7]);
    }

    // ── Business logic ────────────────────────────────────────────────────
    /**
     * Validates login credentials.
     */
    public boolean authenticate(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    /**
     * Returns the customer's full name.
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Checks if this customer is an admin.
     */
    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(role);
    }

    // ── Getters & Setters ─────────────────────────────────────────────────
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    @Override
    public String toString() {
        return "Customer{id=" + customerId + ", name=" + getFullName() + ", email=" + email + "}";
    }
}
