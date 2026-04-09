<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>My Tickets — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    .ticket-strip {
      background: white; border-radius: var(--radius);
      box-shadow: var(--shadow); overflow: hidden;
      display: flex; margin-bottom: 1.25rem;
      position: relative;
    }
    .ticket-strip-left {
      width: 120px; flex-shrink: 0;
      display: flex; align-items: center; justify-content: center;
      font-size: 3rem; color: white;
      writing-mode: initial; padding: 1.5rem;
    }
    .ticket-strip-divider {
      width: 1px; flex-shrink: 0;
      background: repeating-linear-gradient(
        to bottom, transparent 0px, transparent 8px,
        var(--gray-200) 8px, var(--gray-200) 16px);
      margin: 12px 0;
    }
    .ticket-strip-body { flex: 1; padding: 1.5rem; }
    .ticket-strip-right {
      width: 120px; flex-shrink: 0;
      display: flex; flex-direction: column;
      align-items: center; justify-content: center;
      padding: 1rem; border-left: 1px dashed var(--gray-200);
      gap: 0.5rem;
    }
    .qr-box {
      width: 72px; height: 72px; background: var(--gray-100);
      border-radius: 8px; display: flex; align-items: center;
      justify-content: center; font-size: 2.5rem;
    }
    .ticket-number { font-size: 0.7rem; color: var(--gray-600); text-align: center; font-weight: 600; }
  </style>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<div class="page-header">
  <div class="container">
    <h1>🎟️ My Tickets</h1>
    <p>Your valid event tickets</p>
  </div>
</div>

<div class="container section" style="padding-top:0">
  <c:choose>
    <c:when test="${empty tickets}">
      <div class="empty-state">
        <div class="empty-icon">🎫</div>
        <h3>No tickets yet</h3>
        <p>Book event tickets to see them here.</p>
        <a href="${pageContext.request.contextPath}/events/list" class="btn btn-primary mt-2">Browse Events</a>
      </div>
    </c:when>
    <c:otherwise>
      <c:forEach var="row" items="${tickets}">
        <c:set var="ticket"  value="${row[0]}"/>
        <c:set var="event"   value="${row[1]}"/>
        <c:set var="booking" value="${row[2]}"/>

        <div class="ticket-strip">
          <div class="ticket-strip-left genre-${not empty event ? event.genre.toLowerCase() : 'other'}">
            <c:choose>
              <c:when test="${not empty event and event.genre == 'Music'}">🎵</c:when>
              <c:when test="${not empty event and event.genre == 'Sports'}">⚽</c:when>
              <c:when test="${not empty event and event.genre == 'Comedy'}">😂</c:when>
              <c:when test="${not empty event and event.genre == 'Theater'}">🎭</c:when>
              <c:when test="${not empty event and event.genre == 'Festival'}">🎪</c:when>
              <c:when test="${not empty event and event.genre == 'Conference'}">💼</c:when>
              <c:otherwise>🎟️</c:otherwise>
            </c:choose>
          </div>
          <div class="ticket-strip-divider"></div>
          <div class="ticket-strip-body">
            <div style="font-size:1.15rem;font-weight:700;color:var(--dark);margin-bottom:0.4rem">
              ${not empty event ? event.name : 'Event'}
            </div>
            <div style="display:grid;grid-template-columns:1fr 1fr;gap:0.5rem;font-size:0.85rem;color:var(--gray-600)">
              <span>📅 ${not empty event ? event.formattedDate : 'N/A'}</span>
              <span>🕐 ${not empty event ? event.eventTime : 'N/A'}</span>
              <span>📍 ${not empty event ? event.venue : 'N/A'}</span>
              <span>💺 Seat: <strong>${ticket.seatNumber}</strong></span>
              <c:if test="${not empty booking}">
                <span>🎫 Qty: <strong>${booking.quantity}</strong></span>
                <span>💰 LKR <fmt:formatNumber value="${booking.totalAmount}" pattern="#,##0.00"/></span>
              </c:if>
            </div>
            <div style="margin-top:0.75rem">
              <c:choose>
                <c:when test="${ticket.status == 'VALID'}">
                  <span class="badge badge-success">✓ Valid Ticket</span>
                </c:when>
                <c:when test="${ticket.status == 'CANCELLED'}">
                  <span class="badge badge-danger">Cancelled</span>
                </c:when>
                <c:otherwise>
                  <span class="badge badge-gray">${ticket.status}</span>
                </c:otherwise>
              </c:choose>
            </div>
          </div>
          <div class="ticket-strip-right">
            <div class="qr-box">📱</div>
            <div class="ticket-number">${ticket.displayCode}</div>
          </div>
        </div>
      </c:forEach>

      <div class="alert alert-info mt-2">
        ℹ️ QR codes are simulated for academic purposes. In a real system, each ticket would have a scannable QR code.
      </div>
    </c:otherwise>
  </c:choose>
</div>

<footer><p>🎟️ EventTick — Academic Project SE1020</p></footer>
</body>
</html>
