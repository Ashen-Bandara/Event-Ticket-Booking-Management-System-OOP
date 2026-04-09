package com.eventticket.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Payment class — represents a simulated payment transaction (academic purpose only).
 * Responsibilities: Process payment, generate invoice, handle refunds.
 * CRC: Collaborates with Booking and Customer classes.
 *
 * NOTE: This is a MOCK payment system for academic purposes only.
 * No real payment processing occurs.
 */
public class Payment {

    private String paymentId;
    private String bookingId;
    private String customerId;
    private double amount;
    private String paymentMethod;   // CREDIT_CARD, DEBIT_CARD, BANK_TRANSFER (mock)
    private String status;          // SUCCESS, FAILED, REFUNDED
    private LocalDateTime paymentTime;
    private String transactionRef;  // Mock transaction reference

    private static final DateTimeFormatter DT_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Payment() {}

    public Payment(String paymentId, String bookingId, String customerId,
                   double amount, String paymentMethod, String status,
                   LocalDateTime paymentTime, String transactionRef) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.paymentTime = paymentTime;
        this.transactionRef = transactionRef;
    }

    // ── File serialization ────────────────────────────────────────────────
    public String toFileString() {
        return paymentId + "|" + bookingId + "|" + customerId + "|"
                + amount + "|" + paymentMethod + "|" + status + "|"
                + paymentTime.format(DT_FORMAT) + "|" + transactionRef;
    }

    public static Payment fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 8) return null;
        return new Payment(
                parts[0], parts[1], parts[2],
                Double.parseDouble(parts[3]),
                parts[4], parts[5],
                LocalDateTime.parse(parts[6], DT_FORMAT),
                parts[7]
        );
    }

    // ── Business logic ────────────────────────────────────────────────────
    /**
     * Simulates payment processing — always succeeds for academic demo.
     * In production, this would call a real payment gateway.
     */
    public static Payment processMockPayment(String bookingId, String customerId,
                                              double amount, String paymentMethod) {
        String paymentId = "PAY-" + System.currentTimeMillis();
        String transactionRef = "TXN" + String.format("%010d", (long)(Math.random() * 9999999999L));
        return new Payment(paymentId, bookingId, customerId, amount,
                paymentMethod, "SUCCESS", LocalDateTime.now(), transactionRef);
    }

    public boolean isSuccessful() {
        return "SUCCESS".equalsIgnoreCase(status);
    }

    public String getFormattedAmount() {
        return String.format("$%.2f", amount);
    }

    public String getFormattedPaymentTime() {
        return paymentTime != null
                ? paymentTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm"))
                : "";
    }

    // ── Getters & Setters ─────────────────────────────────────────────────
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getPaymentTime() { return paymentTime; }
    public void setPaymentTime(LocalDateTime paymentTime) { this.paymentTime = paymentTime; }

    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
}
