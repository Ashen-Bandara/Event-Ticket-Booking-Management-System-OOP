<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Manage Events — Admin</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/navbar.jsp"/>
<div class="admin-layout">
  <jsp:include page="sidebar.jsp"/>
  <div class="admin-content">
    <div class="flex-between mb-2">
      <div>
        <h1 style="font-size:1.5rem;font-weight:800;color:var(--dark)">🎭 Manage Events</h1>
        <p style="color:var(--gray-600)">Create, edit and delete events</p>
      </div>
      <a href="${pageContext.request.contextPath}/admin/events/add" class="btn btn-primary">➕ Add Event</a>
    </div>

    <c:if test="${not empty success}"><div class="alert alert-success">✅ ${success}</div></c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">❌ ${error}</div></c:if>

    <div class="card">
      <div class="table-wrap">
        <table>
          <thead>
            <tr><th>ID</th><th>Event Name</th><th>Genre</th><th>Date</th><th>Venue</th><th>Price</th><th>Seats</th><th>Status</th><th>Actions</th></tr>
          </thead>
          <tbody>
            <c:forEach var="e" items="${events}">
              <tr>
                <td style="font-size:0.8rem;color:var(--gray-600)">${e.eventId}</td>
                <td><strong>${e.name}</strong></td>
                <td><span class="badge badge-primary">${e.genre}</span></td>
                <td style="white-space:nowrap;font-size:0.85rem">${e.formattedDate}</td>
                <td style="font-size:0.85rem">${e.venue}</td>
                <td>LKR <fmt:formatNumber value="${e.ticketPrice}" pattern="#,##0"/></td>
                <td>
                  <span style="font-size:0.85rem">${e.bookedSeats}/${e.totalSeats}</span>
                  <div class="seats-bar" style="width:80px;margin-top:4px">
                    <div class="seats-bar-fill" style="width:${e.occupancyPercentage}%"></div>
                  </div>
                </td>
                <td>
                  <c:choose>
                    <c:when test="${e.status == 'ACTIVE'}"><span class="badge badge-success">Active</span></c:when>
                    <c:when test="${e.status == 'CANCELLED'}"><span class="badge badge-danger">Cancelled</span></c:when>
                    <c:otherwise><span class="badge badge-gray">${e.status}</span></c:otherwise>
                  </c:choose>
                </td>
                <td>
                  <div style="display:flex;gap:0.4rem">
                    <a href="${pageContext.request.contextPath}/admin/events/edit?id=${e.eventId}" class="btn btn-outline btn-sm">Edit</a>
                    <a href="${pageContext.request.contextPath}/admin/events/delete?id=${e.eventId}"
                       class="btn btn-danger btn-sm"
                       onclick="return confirm('Delete this event?')">Del</a>
                  </div>
                </td>
              </tr>
            </c:forEach>
            <c:if test="${empty events}">
              <tr><td colspan="9" style="text-align:center;padding:2rem;color:var(--gray-600)">No events found.</td></tr>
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
