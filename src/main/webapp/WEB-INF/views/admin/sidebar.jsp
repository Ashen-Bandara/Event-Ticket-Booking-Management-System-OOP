<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<aside class="sidebar">
  <div class="sidebar-section">
    <div class="sidebar-label">Main</div>
    <a href="${pageContext.request.contextPath}/admin/dashboard" class="sidebar-link ${requestScope['javax.servlet.forward.servlet_path'] contains 'dashboard' ? 'active' : ''}">
      <span class="icon">📊</span> Dashboard
    </a>
  </div>
  <div class="sidebar-section">
    <div class="sidebar-label">Management</div>
    <a href="${pageContext.request.contextPath}/admin/events" class="sidebar-link">
      <span class="icon">🎭</span> Events
    </a>
    <a href="${pageContext.request.contextPath}/admin/customers" class="sidebar-link">
      <span class="icon">👥</span> Customers
    </a>
    <a href="${pageContext.request.contextPath}/admin/bookings" class="sidebar-link">
      <span class="icon">📋</span> Bookings
    </a>
  </div>
  <div class="sidebar-section">
    <div class="sidebar-label">Quick</div>
    <a href="${pageContext.request.contextPath}/admin/events/add" class="sidebar-link">
      <span class="icon">➕</span> Add Event
    </a>
    <a href="${pageContext.request.contextPath}/events/list" class="sidebar-link">
      <span class="icon">🌐</span> View Site
    </a>
    <a href="${pageContext.request.contextPath}/auth/logout" class="sidebar-link">
      <span class="icon">🚪</span> Logout
    </a>
  </div>
</aside>
