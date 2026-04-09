<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>${event.name} — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    .detail-hero {
      background: linear-gradient(135deg, var(--dark) 0%, var(--dark2) 100%);
      color: white; padding: 3rem 0 2rem;
    }
    .detail-layout { display: grid; grid-template-columns: 1fr 340px; gap: 2rem; }
    .detail-img {
      width: 100%; height: 280px; border-radius: var(--radius);
      display: flex; align-items: center; justify-content: center;
      font-size: 6rem; margin-bottom: 1.5rem;
    }
    .booking-panel {
      background: white; border-radius: var(--radius);
      box-shadow: var(--shadow-lg); padding: 2rem;
      position: sticky; top: 88px;
    }
    .price-display {
      font-size: 2rem; font-weight: 800; color: var(--primary);
      margin-bottom: 0.25rem;
    }
    .detail-meta-grid {
      display: grid; grid-template-columns: 1fr 1fr; gap: 1rem;
      margin: 1.5rem 0;
    }
    .meta-item {
      background: var(--gray-50); border-radius: 10px;
      padding: 1rem; text-align: center;
    }
    .meta-item .icon { font-size: 1.5rem; margin-bottom: 0.4rem; }
    .meta-item .label { font-size: 0.72rem; color: var(--gray-600); font-weight: 600; text-transform: uppercase; }
    .meta-item .val { font-size: 0.95rem; font-weight: 700; color: var(--dark); margin-top: 0.15rem; }
    @media(max-width:768px){.detail-layout{grid-template-columns:1fr;}}
  </style>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<div class="detail-hero">
  <div class="container">
    <a href="${pageContext.request.contextPath}/events/list" style="color:rgba(255,255,255,0.6);text-decoration:none;font-size:0.85rem">
      ← Back to Events
    </a>
    <h1 style="font-size:clamp(1.5rem,4vw,2.5rem);font-weight:800;margin-top:0.75rem">${event.name}</h1>
    <p style="color:rgba(255,255,255,0.7);margin-top:0.4rem">
      <span class="badge badge-primary" style="background:rgba(255,255,255,0.15);color:white">${event.genre}</span>
    </p>
  </div>
</div>

<div class="container section">
  <div class="detail-layout">
    <!-- Left: Event Details -->
    <div>
      <div class="detail-img genre-${event.genre.toLowerCase()}">
        <c:choose>
          <c:when test="${event.genre == 'Music'}">🎵</c:when>
          <c:when test="${event.genre == 'Sports'}">⚽</c:when>
          <c:when test="${event.genre == 'Comedy'}">😂</c:when>
          <c:when test="${event.genre == 'Theater'}">🎭</c:when>
          <c:when test="${event.genre == 'Festival'}">🎪</c:when>
          <c:when test="${event.genre == 'Conference'}">💼</c:when>
          <c:otherwise>🎟️</c:otherwise>
        </c:choose>
      </div>

      <div class="detail-meta-grid">
        <div class="meta-item">
          <div class="icon">📅</div>
          <div class="label">Date</div>
          <div class="val">${event.formattedDate}</div>
        </div>
        <div class="meta-item">
          <div class="icon">🕐</div>
          <div class="label">Time</div>
          <div class="val">${event.eventTime}</div>
        </div>
        <div class="meta-item">
          <div class="icon">📍</div>
          <div class="label">Venue</div>
          <div class="val">${event.venue}</div>
        </div>
        <div class="meta-item">
          <div class="icon">💺</div>
          <div class="label">Seats Left</div>
          <div class="val" style="color:${event.availableSeats > 20 ? 'var(--success)' : 'var(--danger)'}">
            ${event.availableSeats} / ${event.totalSeats}
          </div>
        </div>
      </div>

      <div class="card">
        <div class="card-header"><span class="card-title">About This Event</span></div>
        <div class="card-body">
          <p style="color:var(--gray-600);line-height:1.7">${event.description}</p>
        </div>
      </div>

      <!-- Seat Availability Visual -->
      <div class="card mt-2">
        <div class="card-header"><span class="card-title">Seat Availability</span></div>
        <div class="card-body">
          <div style="display:flex;align-items:center;gap:1rem;margin-bottom:0.75rem">
            <div style="flex:1">
              <div class="seats-bar" style="height:10px">
                <div class="seats-bar-fill" style="width:${event.occupancyPercentage}%"></div>
              </div>
            </div>
            <span style="font-size:0.875rem;font-weight:600;color:var(--gray-600)">${event.occupancyPercentage}% filled</span>
          </div>
          <div style="display:flex;gap:1.5rem;font-size:0.85rem">
            <span style="color:var(--success)">✅ ${event.availableSeats} available</span>
            <span style="color:var(--gray-600)">🔒 ${event.bookedSeats} booked</span>
            <span style="color:var(--gray-600)">🪑 ${event.totalSeats} total</span>
          </div>
        </div>
      </div>
    </div>

    <!-- Right: Booking Panel -->
    <div>
      <div class="booking-panel">
        <div style="margin-bottom:0.25rem;font-size:0.8rem;color:var(--gray-600);font-weight:600">TICKET PRICE</div>
        <div class="price-display">
          LKR <fmt:formatNumber value="${event.ticketPrice}" pattern="#,##0.00"/>
        </div>
        <div style="font-size:0.8rem;color:var(--gray-600);margin-bottom:1.5rem">per ticket</div>

        <c:choose>
          <c:when test="${event.availableSeats > 0 and event.active}">
            <c:choose>
              <c:when test="${not empty sessionScope.customerId}">
                <a href="${pageContext.request.contextPath}/booking/book?eventId=${event.eventId}"
                   class="btn btn-primary btn-lg btn-block">
                  🎟️ Book Tickets
                </a>
              </c:when>
              <c:otherwise>
                <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-primary btn-lg btn-block">
                  Login to Book
                </a>
                <p style="text-align:center;margin-top:0.75rem;font-size:0.8rem;color:var(--gray-600)">
                  Don't have an account?
                  <a href="${pageContext.request.contextPath}/auth/register" style="color:var(--primary)">Register</a>
                </p>
              </c:otherwise>
            </c:choose>
          </c:when>
          <c:otherwise>
            <button class="btn btn-ghost btn-lg btn-block" disabled>Sold Out</button>
          </c:otherwise>
        </c:choose>

        <hr class="divider">
        <div style="font-size:0.8rem;color:var(--gray-600)">
          <p>✅ Instant booking confirmation</p>
          <p class="mt-1">📧 Ticket delivered immediately</p>
          <p class="mt-1">🔄 Free cancellation available</p>
          <p class="mt-1">🔒 Secure mock payment (Academic)</p>
        </div>
      </div>
    </div>
  </div>
</div>

<footer>
  <p>🎟️ EventTick — Academic Project SE1020 OOP Module</p>
</footer>
</body>
</html>
