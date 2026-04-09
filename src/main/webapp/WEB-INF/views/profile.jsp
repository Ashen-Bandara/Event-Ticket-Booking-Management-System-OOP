<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>My Profile — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="navbar.jsp"/>
<div class="page-header">
  <div class="container"><h1>👤 My Profile</h1><p>Manage your account details</p></div>
</div>
<div class="container section" style="padding-top:0;max-width:600px">
  <c:if test="${not empty error}"><div class="alert alert-danger">❌ ${error}</div></c:if>
  <c:if test="${not empty success}"><div class="alert alert-success">✅ ${success}</div></c:if>

  <div class="card">
    <div class="card-header">
      <span class="card-title">Account Information</span>
      <span class="badge badge-primary">${customer.role}</span>
    </div>
    <div class="card-body">
      <form method="post" action="${pageContext.request.contextPath}/auth/profile">
        <div class="form-row">
          <div class="form-group">
            <label>First Name</label>
            <input type="text" name="firstName" class="form-control" value="${customer.firstName}" required>
          </div>
          <div class="form-group">
            <label>Last Name</label>
            <input type="text" name="lastName" class="form-control" value="${customer.lastName}" required>
          </div>
        </div>
        <div class="form-group">
          <label>Email (read-only)</label>
          <input type="email" class="form-control" value="${customer.email}" disabled style="background:var(--gray-100)">
        </div>
        <div class="form-group">
          <label>Phone</label>
          <input type="tel" name="phone" class="form-control" value="${customer.phone}">
        </div>
        <div class="form-group">
          <label>Address</label>
          <input type="text" name="address" class="form-control" value="${customer.address}">
        </div>
        <hr class="divider">
        <div class="form-group">
          <label>New Password (leave blank to keep current)</label>
          <input type="password" name="newPassword" class="form-control" placeholder="Enter new password (min. 6 chars)" minlength="6">
        </div>
        <button type="submit" class="btn btn-primary">Save Changes</button>
        <a href="${pageContext.request.contextPath}/events/list" class="btn btn-ghost" style="margin-left:0.5rem">Cancel</a>
      </form>
    </div>
  </div>
</div>
<footer><p>🎟️ EventTick — Academic Project SE1020</p></footer>
</body>
</html>
