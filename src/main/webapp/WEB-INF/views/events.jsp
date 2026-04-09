<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Events — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<!-- Hero -->
<section class="hero">
  <div class="container">
    <h1>Discover Amazing <span>Events</span> 🎉</h1>
    <p>Book tickets for music, sports, comedy, theater and more — all in one place.</p>
    <form class="hero-search" action="${pageContext.request.contextPath}/events/search" method="get">
      <input type="text" name="q" placeholder="Search events, venues, genres..." value="${searchQuery}">
      <button type="submit">🔍 Search</button>
    </form>
  </div>
</section>

<div class="container section">

  <!-- Alerts -->
  <c:if test="${not empty searchQuery}">
    <div class="alert alert-info">🔍 Showing results for: <strong>"${searchQuery}"</strong>
      <a href="${pageContext.request.contextPath}/events/list" style="margin-left:1rem;color:var(--primary)">Clear</a>
    </div>
  </c:if>

  <!-- Filter Bar -->
  <div class="filter-bar">
    <label>Filter by:</label>
    <form method="get" action="${pageContext.request.contextPath}/events/list" style="display:flex;gap:0.75rem;flex-wrap:wrap;align-items:center">
      <select name="genre" class="filter-select" onchange="this.form.submit()">
        <option value="ALL">All Genres</option>
        <c:forEach var="g" items="${genres}">
          <option value="${g}" ${selectedGenre == g ? 'selected' : ''}>${g}</option>
        </c:forEach>
      </select>
      <select name="sort" class="filter-select" onchange="this.form.submit()">
        <option value="date" ${selectedSort == 'date' or empty selectedSort ? 'selected' : ''}>Sort: By Date</option>
        <option value="popularity" ${selectedSort == 'popularity' ? 'selected' : ''}>Sort: By Popularity</option>
      </select>
    </form>
    <div style="margin-left:auto;font-size:0.85rem;color:var(--gray-600)">
      ${events.size()} event(s) found
    </div>
  </div>

  <!-- Events Grid -->
  <c:choose>
    <c:when test="${empty events}">
      <div class="empty-state">
        <div class="empty-icon">🎭</div>
        <h3>No events found</h3>
        <p>Try changing your filters or search term.</p>
        <a href="${pageContext.request.contextPath}/events/list" class="btn btn-primary mt-2">View All Events</a>
      </div>
    </c:when>
    <c:otherwise>
      <div class="events-grid">
        <c:forEach var="event" items="${events}" varStatus="st">
          <div class="event-card fade-in-up delay-${st.index % 3 + 1}">
            <div class="event-card-img">
              <div class="event-card-img-bg genre-${event.genre.toLowerCase()}">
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
              <c:if test="${event.availableSeats <= 20 and event.availableSeats > 0}">
                <span class="event-badge">Almost Full!</span>
              </c:if>
              <c:if test="${event.availableSeats == 0}">
                <span class="event-badge" style="background:var(--danger);color:white">Sold Out</span>
              </c:if>
            </div>
            <div class="event-card-body">
              <div class="event-genre-tag">${event.genre}</div>
              <div class="event-card-title">${event.name}</div>
              <div class="event-card-meta">
                <span>📅 ${event.formattedDate} at ${event.eventTime}</span>
                <span>📍 ${event.venue}</span>
                <span>💺 ${event.availableSeats} seats left</span>
              </div>
              <div class="seats-bar">
                <div class="seats-bar-fill" style="width:${event.occupancyPercentage}%"></div>
              </div>
              <div class="event-card-footer">
                <div class="event-price">
                  <small>from</small>
                  LKR <fmt:formatNumber value="${event.ticketPrice}" pattern="#,##0.00"/>
                </div>
                <c:choose>
                  <c:when test="${event.availableSeats > 0}">
                    <a href="${pageContext.request.contextPath}/events/detail?id=${event.eventId}" class="btn btn-primary btn-sm">View →</a>
                  </c:when>
                  <c:otherwise>
                    <span class="btn btn-ghost btn-sm" style="opacity:0.6">Sold Out</span>
                  </c:otherwise>
                </c:choose>
              </div>
            </div>
          </div>
        </c:forEach>
      </div>
    </c:otherwise>
  </c:choose>
</div>

<footer>
  <p>🎟️ EventTick — Your one-stop ticket booking platform &nbsp;|&nbsp;
     Academic Project &nbsp;|&nbsp; SE1020 OOP Module</p>
</footer>

</body>
</html>
