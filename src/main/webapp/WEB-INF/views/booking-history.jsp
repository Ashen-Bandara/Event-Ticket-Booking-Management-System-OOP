<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>My Bookings — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="navbar.jsp"/>

<div class="page-header">
  <div class="container">
    <h1>📋 My Bookings</h1>
    <p>All your ticket bookings in one place</p>
  </div>
</div>

<div class="container section" style="padding-top:0">
  <c:if test="${not empty error}">
    <div class="alert alert-danger">❌ ${error}</div>
  </c:if>
  <c:if test="${not empty success}">
    <div class="alert alert-success">✅ ${success}</div>
  </c:if>

  <c:choose>
    <c:when test="${empty bookings}">
      <div class="empty-state">
        <div class="empty-icon">🎟️</div>
        <h3>No bookings yet</h3>
        <p>You haven't booked any tickets yet. Browse events and book your first ticket!</p>
        <a href="${pageContext.request.contextPath}/events/list" class="btn btn-primary mt-2">Browse Events</a>
      </div>
    </c:when>
    <c:otherwise>
      <div class="card">
        <div class="card-header">
          <span class="card-title">Booking History (${bookings.size()} total)</span>
          <a href="${pageContext.request.contextPath}/events/list" class="btn btn-primary btn-sm">+ Book More</a>
        </div>
        <div class="table-wrap">
          <table>
            <thead>
              <tr>
                <th>Booking Ref</th>
                <th>Event</th>
                <th>Date</th>
                <th>Seats</th>
                <th>Qty</th>
                <th>Total</th>
                <th>Status</th>
                <th>Booked On</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="pair" items="${bookings}">
                <c:set var="b" value="${pair[0]}"/>
                <c:set var="e" value="${pair[1]}"/>
                <tr>
                  <td><strong style="color:var(--primary)">${b.ticketReference}</strong></td>
                  <td>
                    <div style="font-weight:600">${not empty e ? e.name : 'Unknown Event'}</div>
                    <div style="font-size:0.78rem;color:var(--gray-600)">${not empty e ? e.venue : ''}</div>
                  </td>
                  <td style="white-space:nowrap">${not empty e ? e.formattedDate : 'N/A'}</td>
                  <td>${b.seatNumber}</td>
                  <td>${b.quantity}</td>
                  <td><strong>LKR <fmt:formatNumber value="${b.totalAmount}" pattern="#,##0.00"/></strong></td>
                  <td>
                    <c:choose>
                      <c:when test="${b.status == 'CONFIRMED'}"><span class="badge badge-success">Confirmed</span></c:when>
                      <c:when test="${b.status == 'CANCELLED'}"><span class="badge badge-danger">Cancelled</span></c:when>
                      <c:otherwise><span class="badge badge-warning">${b.status}</span></c:otherwise>
                    </c:choose>
                  </td>
                  <td style="font-size:0.8rem;white-space:nowrap">${b.formattedBookingTime}</td>
                  <td>
                    <c:if test="${b.status == 'CONFIRMED'}">
                      <form method="post" action="${pageContext.request.contextPath}/booking/cancel"
                            onsubmit="return confirm('Cancel this booking?')">
                        <input type="hidden" name="bookingId" value="${b.bookingId}">
                        <button type="submit" class="btn btn-danger btn-sm">Cancel</button>
                      </form>
                    </c:if>
                    <c:if test="${b.status == 'CANCELLED'}">
                      <span style="color:var(--gray-600);font-size:0.8rem">Refunded</span>
                    </c:if>
                  </td>
                </tr>
              </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </c:otherwise>
  </c:choose>
</div>

<footer><p>🎟️ EventTick — Academic Project SE1020</p></footer>
</body>
</html>
