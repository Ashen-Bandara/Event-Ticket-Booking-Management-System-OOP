<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Customers — Admin</title>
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
        <h1 style="font-size:1.5rem;font-weight:800;color:var(--dark)">👥 Customers</h1>
        <p style="color:var(--gray-600)">Registered users — Search, View, Delete</p>
      </div>
    </div>

    <!-- Search -->
    <form method="get" action="${pageContext.request.contextPath}/admin/customers" class="filter-bar">
      <input type="text" name="q" class="form-control" placeholder="Search by name or email..." value="${searchQuery}" style="max-width:320px">
      <button type="submit" class="btn btn-primary">Search</button>
      <c:if test="${not empty searchQuery}">
        <a href="${pageContext.request.contextPath}/admin/customers" class="btn btn-ghost">Clear</a>
      </c:if>
      <span style="margin-left:auto;font-size:0.85rem;color:var(--gray-600)">${customers.size()} result(s)</span>
    </form>

    <div class="card">
      <div class="table-wrap">
        <table>
          <thead>
            <tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Address</th><th>Role</th><th>Actions</th></tr>
          </thead>
          <tbody>
            <c:forEach var="cust" items="${customers}">
              <tr>
                <td style="font-size:0.8rem;color:var(--gray-600)">${cust.customerId}</td>
                <td>
                  <div style="display:flex;align-items:center;gap:0.6rem">
                    <div class="nav-avatar" style="width:28px;height:28px;font-size:0.7rem">
                      ★
                    </div>
                    <strong>${cust.fullName}</strong>
                  </div>
                </td>
                <td>${cust.email}</td>
                <td>${cust.phone}</td>
                <td style="font-size:0.85rem;max-width:180px;overflow:hidden;text-overflow:ellipsis">${cust.address}</td>
                <td>
                  <c:choose>
                    <c:when test="${cust.admin}"><span class="badge badge-primary">Admin</span></c:when>
                    <c:otherwise><span class="badge badge-gray">Customer</span></c:otherwise>
                  </c:choose>
                </td>
                <td>
                  <c:if test="${not cust.admin}">
                    <a href="${pageContext.request.contextPath}/admin/customers/delete?id=${cust.customerId}"
                       class="btn btn-danger btn-sm"
                       onclick="return confirm('Delete customer ${cust.fullName}?')">Delete</a>
                  </c:if>
                </td>
              </tr>
            </c:forEach>
            <c:if test="${empty customers}">
              <tr><td colspan="7" style="text-align:center;padding:2rem;color:var(--gray-600)">No customers found.</td></tr>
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
