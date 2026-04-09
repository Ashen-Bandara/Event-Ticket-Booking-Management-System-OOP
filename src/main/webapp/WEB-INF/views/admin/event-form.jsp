<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>${empty event ? 'Add Event' : 'Edit Event'} — Admin</title>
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
      <h1 style="font-size:1.5rem;font-weight:800;color:var(--dark)">
        ${empty event ? '➕ Add New Event' : '✏️ Edit Event'}
      </h1>
      <a href="${pageContext.request.contextPath}/admin/events" class="btn btn-ghost">← Back</a>
    </div>

    <c:if test="${not empty error}"><div class="alert alert-danger">❌ ${error}</div></c:if>
    <c:if test="${not empty success}"><div class="alert alert-success">✅ ${success}</div></c:if>

    <div class="card" style="max-width:800px">
      <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/admin/events/${empty event ? 'add' : 'edit'}">
          <c:if test="${not empty event}">
            <input type="hidden" name="eventId" value="${event.eventId}">
          </c:if>

          <div class="form-row">
            <div class="form-group" style="grid-column:span 2">
              <label>Event Name *</label>
              <input type="text" name="name" class="form-control" value="${event.name}" placeholder="e.g. Colombo Music Festival 2025" required>
            </div>
          </div>

          <div class="form-group">
            <label>Description</label>
            <textarea name="description" class="form-control" rows="4" placeholder="Describe the event...">${event.description}</textarea>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>Genre *</label>
              <select name="genre" class="form-control" required>
                <c:forEach var="g" items="${genres}">
                  <option value="${g}" ${event.genre == g ? 'selected' : ''}>${g}</option>
                </c:forEach>
              </select>
            </div>
            <div class="form-group">
              <label>Venue *</label>
              <input type="text" name="venue" class="form-control" value="${event.venue}" placeholder="e.g. Nelum Pokuna, Colombo" required>
            </div>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>Event Date *</label>
              <input type="date" name="eventDate" class="form-control"
                     value="${not empty event ? event.eventDate : ''}" required>
            </div>
            <div class="form-group">
              <label>Event Time *</label>
              <input type="text" name="eventTime" class="form-control" value="${event.eventTime}" placeholder="e.g. 07:00 PM" required>
            </div>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>Ticket Price (LKR) *</label>
              <input type="number" name="ticketPrice" class="form-control" value="${event.ticketPrice}" step="0.01" min="0" placeholder="2500.00" required>
            </div>
            <div class="form-group">
              <label>Total Seats *</label>
              <input type="number" name="totalSeats" class="form-control" value="${event.totalSeats}" min="1" placeholder="500" required>
            </div>
          </div>

          <div class="form-group">
            <label>Image URL (optional)</label>
            <input type="text" name="imageUrl" class="form-control" value="${event.imageUrl}" placeholder="Leave blank for default genre image">
          </div>

          <c:if test="${not empty event}">
            <div class="form-group">
              <label>Status</label>
              <select name="status" class="form-control">
                <option value="ACTIVE"    ${event.status == 'ACTIVE' ? 'selected' : ''}>Active</option>
                <option value="CANCELLED" ${event.status == 'CANCELLED' ? 'selected' : ''}>Cancelled</option>
                <option value="COMPLETED" ${event.status == 'COMPLETED' ? 'selected' : ''}>Completed</option>
              </select>
            </div>
          </c:if>

          <div style="display:flex;gap:0.75rem;margin-top:0.5rem">
            <button type="submit" class="btn btn-primary btn-lg">
              ${empty event ? '➕ Create Event' : '💾 Save Changes'}
            </button>
            <a href="${pageContext.request.contextPath}/admin/events" class="btn btn-ghost btn-lg">Cancel</a>
          </div>
        </form>
      </div>
    </div>
  </div>
</div>
<footer style="margin-top:0"><p>🎟️ EventTick Admin</p></footer>
</body>
</html>
