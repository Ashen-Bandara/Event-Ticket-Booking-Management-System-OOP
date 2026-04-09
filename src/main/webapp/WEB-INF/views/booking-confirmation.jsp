<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Booking Confirmed — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    body { background: var(--gray-100); }
    @keyframes popIn { from { transform:scale(0.5); opacity:0; } to { transform:scale(1); opacity:1; } }
    .checkmark { animation: popIn 0.5s cubic-bezier(0.175, 0.885, 0.32, 1.275); }
  </style>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<div class="container section">
  <div class="confirmation-box">
    <div class="confirmation-header">
      <div class="confirmation-icon checkmark">✅</div>
      <h2 style="font-size:1.5rem;font-weight:800">Booking Confirmed!</h2>
      <p style="color:rgba(255,255,255,0.8);margin-top:0.4rem">Your tickets have been booked successfully</p>
    </div>
    <div class="confirmation-body">
      <c:if test="${not empty booking and not empty event}">
        <div class="info-row">
          <span class="label">Booking Reference</span>
          <span class="value" style="color:var(--primary);font-size:1.05rem">${booking.ticketReference}</span>
        </div>
        <div class="info-row">
          <span class="label">Event</span>
          <span class="value">${event.name}</span>
        </div>
        <div class="info-row">
          <span class="label">Date & Time</span>
          <span class="value">${event.formattedDate} at ${event.eventTime}</span>
        </div>
        <div class="info-row">
          <span class="label">Venue</span>
          <span class="value">${event.venue}</span>
        </div>
        <div class="info-row">
          <span class="label">Seats</span>
          <span class="value">${booking.seatNumber}</span>
        </div>
        <div class="info-row">
          <span class="label">Quantity</span>
          <span class="value">${booking.quantity} ticket(s)</span>
        </div>
        <div class="info-row">
          <span class="label">Total Paid</span>
          <span class="value" style="color:var(--success);font-size:1.1rem">
            LKR <fmt:formatNumber value="${booking.totalAmount}" pattern="#,##0.00"/>
          </span>
        </div>
        <div class="info-row">
          <span class="label">Payment Status</span>
          <span class="badge badge-success">${booking.paymentStatus}</span>
        </div>
        <div class="info-row">
          <span class="label">Transaction Ref</span>
          <span class="value" style="font-size:0.8rem;color:var(--gray-600)">${booking.paymentReference}</span>
        </div>
        <div class="info-row">
          <span class="label">Booked On</span>
          <span class="value">${booking.formattedBookingTime}</span>
        </div>
      </c:if>

      <div style="margin-top:1.5rem;display:flex;gap:0.75rem;flex-wrap:wrap">
        <a href="${pageContext.request.contextPath}/booking/ticket" class="btn btn-primary">🎟️ View My Tickets</a>
        <a href="${pageContext.request.contextPath}/booking/history" class="btn btn-outline">📋 My Bookings</a>
        <a href="${pageContext.request.contextPath}/events/list" class="btn btn-ghost">Browse Events</a>
      </div>

      <div class="alert alert-info" style="margin-top:1.5rem">
        ℹ️ <strong>Academic Project Notice:</strong> No real payment has been processed.
        This is a simulated booking system for SE1020 OOP Module.
      </div>
    </div>
  </div>
</div>

<footer><p>🎟️ EventTick — Academic Project SE1020</p></footer>
</body>
</html>
