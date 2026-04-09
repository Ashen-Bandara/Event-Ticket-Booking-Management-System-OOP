<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Booking Detail — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="navbar.jsp"/>
<div class="page-header">
  <div class="container">
    <h1>🎟️ Booking Detail</h1>
    <p>Reference: ${booking.ticketReference}</p>
  </div>
</div>
<div class="container section" style="padding-top:0;max-width:600px">
  <div class="confirmation-box">
    <div class="confirmation-header">
      <div class="confirmation-icon">
        <c:choose>
          <c:when test="${booking.status == 'CONFIRMED'}">✅</c:when>
          <c:when test="${booking.status == 'CANCELLED'}">❌</c:when>
          <c:otherwise>⏳</c:otherwise>
        </c:choose>
      </div>
      <h2 style="font-size:1.25rem;font-weight:700">${booking.status}</h2>
      <p style="color:rgba(255,255,255,0.75)">${event.name}</p>
    </div>
    <div class="confirmation-body">
      <div class="info-row"><span class="label">Booking Reference</span><span class="value" style="color:var(--primary)">${booking.ticketReference}</span></div>
      <div class="info-row"><span class="label">Event</span><span class="value">${event.name}</span></div>
      <div class="info-row"><span class="label">Date & Time</span><span class="value">${event.formattedDate} at ${event.eventTime}</span></div>
      <div class="info-row"><span class="label">Venue</span><span class="value">${event.venue}</span></div>
      <div class="info-row"><span class="label">Seats</span><span class="value">${booking.seatNumber}</span></div>
      <div class="info-row"><span class="label">Quantity</span><span class="value">${booking.quantity} ticket(s)</span></div>
      <div class="info-row">
        <span class="label">Total Amount</span>
        <span class="value" style="color:var(--success);font-size:1.1rem">LKR <fmt:formatNumber value="${booking.totalAmount}" pattern="#,##0.00"/></span>
      </div>
      <div class="info-row"><span class="label">Payment</span><span class="badge badge-success">${booking.paymentStatus}</span></div>
      <div class="info-row"><span class="label">Transaction Ref</span><span class="value" style="font-size:0.8rem;color:var(--gray-600)">${booking.paymentReference}</span></div>
      <div class="info-row"><span class="label">Booked On</span><span class="value">${booking.formattedBookingTime}</span></div>

      <div style="display:flex;gap:0.75rem;margin-top:1.5rem;flex-wrap:wrap">
        <a href="${pageContext.request.contextPath}/booking/history" class="btn btn-outline">← My Bookings</a>
        <a href="${pageContext.request.contextPath}/booking/ticket" class="btn btn-primary">View Tickets</a>
        <c:if test="${booking.status == 'CONFIRMED'}">
          <form method="post" action="${pageContext.request.contextPath}/booking/cancel" style="display:inline" onsubmit="return confirm('Cancel this booking?')">
            <input type="hidden" name="bookingId" value="${booking.bookingId}">
            <button type="submit" class="btn btn-danger">Cancel Booking</button>
          </form>
        </c:if>
      </div>
    </div>
  </div>
</div>
<footer><p>🎟️ EventTick — Academic Project SE1020</p></footer>
</body>
</html>
