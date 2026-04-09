<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Admin Dashboard — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/navbar.jsp"/>

<div class="admin-layout">
  <jsp:include page="sidebar.jsp"/>

  <div class="admin-content">
    <div style="margin-bottom:2rem">
      <h1 style="font-size:1.75rem;font-weight:800;color:var(--dark)">Dashboard</h1>
      <p style="color:var(--gray-600)">Welcome back, ${sessionScope.customerName}! Here's your system overview.</p>
    </div>

    <!-- Stats -->
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon violet">🎭</div>
        <div><div class="stat-value">${totalEvents}</div><div class="stat-label">Total Events</div></div>
      </div>
      <div class="stat-card">
        <div class="stat-icon green">✅</div>
        <div><div class="stat-value">${activeEvents}</div><div class="stat-label">Active Events</div></div>
      </div>
      <div class="stat-card">
        <div class="stat-icon amber">👥</div>
        <div><div class="stat-value">${totalCustomers}</div><div class="stat-label">Customers</div></div>
      </div>
      <div class="stat-card">
        <div class="stat-icon blue">🎟️</div>
        <div><div class="stat-value">${confirmedBookings}</div><div class="stat-label">Confirmed Bookings</div></div>
      </div>
      <div class="stat-card" style="grid-column:span 2">
        <div class="stat-icon green">💰</div>
        <div>
          <div class="stat-value" style="font-size:1.5rem">
            LKR <fmt:formatNumber value="${totalRevenue}" pattern="#,##0.00"/>
          </div>
          <div class="stat-label">Total Revenue</div>
        </div>
      </div>
    </div>

    <!-- Recent Bookings -->
    <div class="card mb-2">
      <div class="card-header">
        <span class="card-title">Recent Bookings</span>
        <a href="${pageContext.request.contextPath}/admin/bookings" class="btn btn-ghost btn-sm">View All</a>
      </div>
      <div class="table-wrap">
        <table>
          <thead>
            <tr><th>Ref</th><th>Customer ID</th><th>Event ID</th><th>Amount</th><th>Status</th><th>Date</th></tr>
          </thead>
          <tbody>
            <c:forEach var="b" items="${recentBookings}">
              <tr>
                <td><strong style="color:var(--primary)">${b.ticketReference}</strong></td>
                <td>${b.customerId}</td>
                <td>${b.eventId}</td>
                <td>LKR <fmt:formatNumber value="${b.totalAmount}" pattern="#,##0.00"/></td>
                <td>
                  <c:choose>
                    <c:when test="${b.status == 'CONFIRMED'}"><span class="badge badge-success">Confirmed</span></c:when>
                    <c:when test="${b.status == 'CANCELLED'}"><span class="badge badge-danger">Cancelled</span></c:when>
                    <c:otherwise><span class="badge badge-warning">${b.status}</span></c:otherwise>
                  </c:choose>
                </td>
                <td style="font-size:0.8rem">${b.formattedBookingTime}</td>
              </tr>
            </c:forEach>
            <c:if test="${empty recentBookings}">
              <tr><td colspan="6" style="text-align:center;color:var(--gray-600);padding:2rem">No bookings yet.</td></tr>
            </c:if>
          </tbody>
        </table>
      </div>
    </div>

    <!-- Quick Actions -->
    <div class="card">
      <div class="card-header"><span class="card-title">Quick Actions</span></div>
      <div class="card-body" style="display:flex;gap:0.75rem;flex-wrap:wrap">
        <a href="${pageContext.request.contextPath}/admin/events/add" class="btn btn-primary">➕ Add New Event</a>
        <a href="${pageContext.request.contextPath}/admin/events" class="btn btn-outline">🎭 Manage Events</a>
        <a href="${pageContext.request.contextPath}/admin/customers" class="btn btn-ghost">👥 View Customers</a>
        <a href="${pageContext.request.contextPath}/events/list" class="btn btn-ghost">🌐 View Site</a>
      </div>
    </div>
  </div>
</div>

<footer style="margin-top:0"><p>🎟️ EventTick Admin — SE1020 OOP Module</p></footer>
</body>
</html>
