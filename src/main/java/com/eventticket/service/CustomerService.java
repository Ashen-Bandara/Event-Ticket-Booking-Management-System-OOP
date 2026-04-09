package com.eventticket.service;

import com.eventticket.model.Customer;
import com.eventticket.util.FileUtil;

import java.io.IOException;
import java.util.List;

/**
 * CustomerService — handles business logic for customer management.
 * CRUD operations: Register (Create), Search (Read), Update, Delete.
 */
public class CustomerService {

    /**
     * Registers a new customer. Returns error message or null on success.
     */
    public String registerCustomer(String firstName, String lastName,
                                   String email, String password,
                                   String phone, String address) throws IOException {
        // Validation
        if (firstName == null || firstName.trim().isEmpty()) return "First name is required.";
        if (email == null || !email.contains("@")) return "Valid email is required.";
        if (password == null || password.length() < 6) return "Password must be at least 6 characters.";

        // Check duplicate email
        if (FileUtil.findCustomerByEmail(email) != null) {
            return "Email already registered.";
        }

        String customerId = FileUtil.generateCustomerId();
        Customer customer = new Customer(customerId, firstName.trim(), lastName.trim(),
                email.toLowerCase().trim(), password, phone, address, "customer");
        FileUtil.writeCustomer(customer);
        return null; // null = success
    }

    /**
     * Authenticates a customer login.
     */
    public Customer login(String email, String password) throws IOException {
        Customer customer = FileUtil.findCustomerByEmail(email);
        if (customer != null && customer.authenticate(email, password)) {
            return customer;
        }
        return null;
    }

    /**
     * Retrieves a customer by ID.
     */
    public Customer getCustomerById(String customerId) throws IOException {
        return FileUtil.findCustomerById(customerId);
    }

    /**
     * Returns all customers (admin use).
     */
    public List<Customer> getAllCustomers() throws IOException {
        return FileUtil.readAllCustomers();
    }

    /**
     * Updates customer profile details.
     */
    public String updateCustomer(String customerId, String firstName, String lastName,
                                  String phone, String address, String newPassword) throws IOException {
        Customer customer = FileUtil.findCustomerById(customerId);
        if (customer == null) return "Customer not found.";

        if (firstName != null && !firstName.trim().isEmpty()) customer.setFirstName(firstName.trim());
        if (lastName != null && !lastName.trim().isEmpty()) customer.setLastName(lastName.trim());
        if (phone != null) customer.setPhone(phone);
        if (address != null) customer.setAddress(address);
        if (newPassword != null && newPassword.length() >= 6) customer.setPassword(newPassword);

        FileUtil.updateCustomer(customer);
        return null;
    }

    /**
     * Deletes a customer account (admin use).
     */
    public void deleteCustomer(String customerId) throws IOException {
        FileUtil.deleteCustomer(customerId);
    }

    /**
     * Searches customers by name or email.
     */
    public List<Customer> searchCustomers(String query) throws IOException {
        List<Customer> all = FileUtil.readAllCustomers();
        if (query == null || query.trim().isEmpty()) return all;
        String q = query.toLowerCase().trim();
        return all.stream()
                .filter(c -> c.getFullName().toLowerCase().contains(q)
                        || c.getEmail().toLowerCase().contains(q))
                .collect(java.util.stream.Collectors.toList());
    }
}
