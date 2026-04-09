<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Book Tickets — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    .book-layout { display:grid; grid-template-columns:1fr 360px; gap:2rem; }
    .order-summary {
      background:white; border-radius:var(--radius);
      box-shadow:var(--shadow-lg); padding:1.75rem;
      position:sticky; top:88px;
    }
    .qty-control { display:flex; align-items:center; gap:0.5rem; }
    .qty-btn {
      width:36px; height:36px; border-radius:8px;
      background:var(--gray-100); border:none; cursor:pointer;
      font-size:1.1rem; font-weight:700; transition:background 0.2s;
    }
    .qty-btn:hover { background:var(--primary-light); color:var(--primary); }
    #qty-input {
      width:60px; text-align:center; font-size:1.1rem; font-weight:700;
      border:1.5px solid var(--gray-200); border-radius:8px; padding:0.4rem;
    }
    .payment-option {
      border:2px solid var(--gray-200); border-radius:10px;
      padding:0.875rem 1rem; cursor:pointer; transition:all 0.2s;
      display:flex; align-items:center; gap:0.75rem; margin-bottom:0.6rem;
    }
    .payment-option:hover { border-color:var(--primary); background:var(--primary-light); }
    .payment-option input[type=radio] { accent-color:var(--primary); width:16px; height:16px; }
    .payment-option.selected { border-color:var(--primary); background:var(--primary-light); }
    @media(max-width:768px){.book-layout{grid-template-columns:1fr;}}
  </style>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<div class="page-header">
  <div class="container">
    <h1>🎟️ Book Tickets</h1>
    <p>Complete your booking for ${event.name}</p>
  </div>
</div>

<div class="container section" style="padding-top:0">
  <c:if test="${not empty error}">
    <div class="alert alert-danger">❌ ${error}</div>
  </c:if>

  <div class="book-layout">
    <!-- Left: Form -->
    <div>
      <!-- Event Info Card -->
      <div class="card mb-2">
        <div class="card-body" style="display:flex;gap:1.25rem;align-items:center">
          <div class="genre-${event.genre.toLowerCase()}" style="width:72px;height:72px;border-radius:12px;display:flex;align-items:center;justify-content:center;font-size:2rem;flex-shrink:0">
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
          <div>
            <div style="font-weight:700;font-size:1.05rem;color:var(--dark)">${event.name}</div>
            <div style="color:var(--gray-600);font-size:0.85rem;margin-top:0.3rem">
              📅 ${event.formattedDate} &nbsp;•&nbsp; 🕐 ${event.eventTime}
            </div>
            <div style="color:var(--gray-600);font-size:0.85rem">📍 ${event.venue}</div>
          </div>
        </div>
      </div>

      <form method="post" action="${pageContext.request.contextPath}/booking/book" id="bookingForm">
        <input type="hidden" name="eventId" value="${event.eventId}">

        <!-- Quantity -->
        <div class="card mb-2">
          <div class="card-header"><span class="card-title">Number of Tickets</span></div>
          <div class="card-body">
            <div class="qty-control">
              <button type="button" class="qty-btn" onclick="changeQty(-1)">−</button>
              <input type="number" id="qty-input" name="quantity" value="1" min="1" max="${event.availableSeats}" readonly>
              <button type="button" class="qty-btn" onclick="changeQty(1)">+</button>
              <span style="color:var(--gray-600);font-size:0.85rem;margin-left:0.5rem">
                Max ${event.availableSeats} available
              </span>
            </div>
          </div>
        </div>

        <!-- Payment Method -->
        <div class="card mb-2">
          <div class="card-header"><span class="card-title">Payment Method</span>
            <span style="font-size:0.75rem;color:var(--gray-600);background:var(--gray-100);padding:0.2rem 0.6rem;border-radius:20px">🔒 Mock — Academic Only</span>
          </div>
          <div class="card-body">
            <label class="payment-option">
              <input type="radio" name="paymentMethod" value="CREDIT_CARD" checked>
              <span style="font-size:1.3rem">💳</span>
              <div>
                <div style="font-weight:600">Credit Card</div>
                <div style="font-size:0.78rem;color:var(--gray-600)">Visa / Mastercard (simulated)</div>
              </div>
            </label>
            <label class="payment-option">
              <input type="radio" name="paymentMethod" value="DEBIT_CARD">
              <span style="font-size:1.3rem">🏦</span>
              <div>
                <div style="font-weight:600">Debit Card</div>
                <div style="font-size:0.78rem;color:var(--gray-600)">Bank debit card (simulated)</div>
              </div>
            </label>
            <label class="payment-option">
              <input type="radio" name="paymentMethod" value="BANK_TRANSFER">
              <span style="font-size:1.3rem">🔄</span>
              <div>
                <div style="font-weight:600">Bank Transfer</div>
                <div style="font-size:0.78rem;color:var(--gray-600)">Online bank transfer (simulated)</div>
              </div>
            </label>
            <div class="alert alert-info" style="margin-top:1rem;margin-bottom:0">
              ℹ️ This is an academic project. No real payment is processed.
            </div>
          </div>
        </div>

        <!-- Submit -->
        <button type="submit" class="btn btn-primary btn-lg btn-block">
          🎟️ Confirm Booking & Pay
        </button>
      </form>
    </div>

    <!-- Right: Order Summary -->
    <div>
      <div class="order-summary">
        <div style="font-weight:700;font-size:1rem;margin-bottom:1.25rem;color:var(--dark)">Order Summary</div>
        <div class="info-row">
          <span class="label">Event</span>
          <span class="value" style="max-width:160px;text-align:right">${event.name}</span>
        </div>
        <div class="info-row">
          <span class="label">Price per ticket</span>
          <span class="value">LKR <fmt:formatNumber value="${event.ticketPrice}" pattern="#,##0.00"/></span>
        </div>
        <div class="info-row">
          <span class="label">Quantity</span>
          <span class="value" id="summary-qty">1</span>
        </div>
        <hr class="divider">
        <div class="info-row">
          <span style="font-weight:700;font-size:1rem">Total</span>
          <span style="font-weight:800;font-size:1.25rem;color:var(--primary)" id="summary-total">
            LKR <fmt:formatNumber value="${event.ticketPrice}" pattern="#,##0.00"/>
          </span>
        </div>
        <div style="margin-top:1rem;font-size:0.8rem;color:var(--gray-600)">
          <p>✅ Instant confirmation</p>
          <p class="mt-1">🔄 Free cancellation</p>
        </div>
      </div>
    </div>
  </div>
</div>

<footer><p>🎟️ EventTick — Academic Project SE1020</p></footer>

<script>
  const pricePerTicket = ${event.ticketPrice};
  function changeQty(delta) {
    const input = document.getElementById('qty-input');
    const max = parseInt(input.max);
    let val = parseInt(input.value) + delta;
    if (val < 1) val = 1;
    if (val > max) val = max;
    input.value = val;
    document.getElementById('summary-qty').textContent = val;
    const total = (pricePerTicket * val).toLocaleString('en-US', {minimumFractionDigits:2,maximumFractionDigits:2});
    document.getElementById('summary-total').textContent = 'LKR ' + total;
  }
  // Highlight selected payment option
  document.querySelectorAll('.payment-option').forEach(opt => {
    opt.addEventListener('click', () => {
      document.querySelectorAll('.payment-option').forEach(o => o.classList.remove('selected'));
      opt.classList.add('selected');
    });
  });
  document.querySelector('.payment-option').classList.add('selected');
</script>
</body>
</html>
