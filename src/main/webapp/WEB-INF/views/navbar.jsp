<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<nav class="navbar">
  <a href="${pageContext.request.contextPath}/" class="navbar-brand">
    <div class="logo-icon">🎟️</div>
    Event<span>Tick</span>
  </a>
  <ul class="navbar-nav">
    <li><a href="${pageContext.request.contextPath}/events/list">Events</a></li>
    <c:if test="${not empty sessionScope.customerId and not sessionScope.isAdmin}">
      <li><a href="${pageContext.request.contextPath}/booking/history">My Bookings</a></li>
      <li><a href="${pageContext.request.contextPath}/booking/ticket">My Tickets</a></li>
      <li><a href="${pageContext.request.contextPath}/auth/profile">Profile</a></li>
    </c:if>
    <c:if test="${sessionScope.isAdmin}">
      <li><a href="${pageContext.request.contextPath}/admin/dashboard">&#9881; Admin</a></li>
    </c:if>
  </ul>
  <div class="nav-user">
    <c:choose>
      <c:when test="${not empty sessionScope.customerId}">
        <div class="nav-avatar">${sessionScope.customerInitial}</div>
        <span>${sessionScope.customerName}</span>
        <a href="${pageContext.request.contextPath}/auth/logout" class="btn-logout">Logout</a>
      </c:when>
      <c:otherwise>
        <a href="${pageContext.request.contextPath}/auth/login" class="btn-logout" style="border-color:rgba(255,255,255,0.3)">Login</a>
        <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-accent btn-sm">Register</a>
      </c:otherwise>
    </c:choose>
  </div>
</nav>
