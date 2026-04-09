<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Bookings — Admin</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/navbar.jsp"/>
<div class="admin-layout">
  <jsp:include page="sidebar.jsp"/>
  <div class="admin-content">
    <div class="mb-2">
      <h1 style="font-size:1.5rem;font-weight:800;color:var(--dark)">📋 All Bookings</h1>
      <p style="color:var(--gray-600)">Complete booking history — processed in queue order (FIFO)</p>
    </div>
    <div class="alert alert-info">
      ℹ️ Bookings are processed using an <strong>ArrayQueue (FIFO)</strong> — first-come, first-served order.
    </div>
    <div class="card">
      <div class="card-header">
        <span class="card-title">All Bookings (${bookings.size()} total)</span>
      </div>
      <div class="table-wrap">
        <table>
          <thead>
            <tr><th>Ref</th><th>Booking ID</th><th>Customer</th><th>Event</th><th>Seats</th><th>Qty</th><th>Total</th><th>Payment</th><th>Status</th><th>Date</th></tr>
          </thead>
          <tbody>
            <c:forEach var="b" items="${bookings}">
              <tr>
                <td><strong style="color:var(--primary)">${b.ticketReference}</strong></td>
                <td style="font-size:0.75rem;color:var(--gray-600)">${b.bookingId}</td>
                <td style="font-size:0.85rem">${b.customerId}</td>
                <td style="font-size:0.85rem">${b.eventId}</td>
                <td style="font-size:0.85rem">${b.seatNumber}</td>
                <td>${b.quantity}</td>
                <td><strong>LKR <fmt:formatNumber value="${b.totalAmount}" pattern="#,##0.00"/></strong></td>
                <td>
                  <c:choose>
                    <c:when test="${b.paymentStatus == 'PAID'}"><span class="badge badge-success">Paid</span></c:when>
                    <c:when test="${b.paymentStatus == 'REFUNDED'}"><span class="badge badge-warning">Refunded</span></c:when>
                    <c:otherwise><span class="badge badge-gray">${b.paymentStatus}</span></c:otherwise>
                  </c:choose>
                </td>
                <td>
                  <c:choose>
                    <c:when test="${b.status == 'CONFIRMED'}"><span class="badge badge-success">Confirmed</span></c:when>
                    <c:when test="${b.status == 'CANCELLED'}"><span class="badge badge-danger">Cancelled</span></c:when>
                    <c:otherwise><span class="badge badge-warning">${b.status}</span></c:otherwise>
                  </c:choose>
                </td>
                <td style="font-size:0.78rem;white-space:nowrap">${b.formattedBookingTime}</td>
              </tr>
            </c:forEach>
            <c:if test="${empty bookings}">
              <tr><td colspan="10" style="text-align:center;padding:2rem;color:var(--gray-600)">No bookings yet.</td></tr>
            </c:if>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</div>
<footer style="margin-top:0"><p>🎟️ EventTick Admin</p></footer>
</body>
</html>
