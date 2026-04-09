<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Register — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    body { background: linear-gradient(135deg, var(--dark) 0%, var(--dark2) 50%, #4C1D95 100%); min-height:100vh; }
    .auth-wrap { min-height:100vh; display:flex; align-items:center; justify-content:center; padding:2rem; }
    .auth-card { background:white; border-radius:20px; box-shadow:0 20px 60px rgba(0,0,0,0.3); width:100%; max-width:520px; overflow:hidden; }
    .auth-header { background:linear-gradient(135deg, var(--primary), var(--dark2)); color:white; padding:2rem; text-align:center; }
    .auth-logo { font-size:2.5rem; margin-bottom:0.5rem; }
    .auth-body { padding:2rem; }
  </style>
</head>
<body>
<div class="auth-wrap">
  <div class="auth-card">
    <div class="auth-header">
      <div class="auth-logo">🎟️</div>
      <h2 style="font-size:1.5rem;font-weight:700">Create Account</h2>
      <p style="color:rgba(255,255,255,0.7);font-size:0.875rem">Join EventTick and start booking tickets</p>
    </div>
    <div class="auth-body">
      <c:if test="${not empty error}">
        <div class="alert alert-danger">❌ ${error}</div>
      </c:if>

      <form method="post" action="${pageContext.request.contextPath}/auth/register">
        <div class="form-row">
          <div class="form-group">
            <label>First Name *</label>
            <input type="text" name="firstName" class="form-control" placeholder="Kasun" required>
          </div>
          <div class="form-group">
            <label>Last Name *</label>
            <input type="text" name="lastName" class="form-control" placeholder="Perera" required>
          </div>
        </div>
        <div class="form-group">
          <label>Email Address *</label>
          <input type="email" name="email" class="form-control" placeholder="kasun@gmail.com" required>
        </div>
        <div class="form-group">
          <label>Password * (min. 6 characters)</label>
          <input type="password" name="password" class="form-control" placeholder="Enter password" required minlength="6">
        </div>
        <div class="form-group">
          <label>Phone Number</label>
          <input type="tel" name="phone" class="form-control" placeholder="0771234567">
        </div>
        <div class="form-group">
          <label>Address</label>
          <input type="text" name="address" class="form-control" placeholder="123 Main Street, Colombo">
        </div>
        <button type="submit" class="btn btn-primary btn-block btn-lg">Create Account →</button>
      </form>

      <p style="text-align:center;margin-top:1.25rem;font-size:0.875rem;color:var(--gray-600)">
        Already have an account?
        <a href="${pageContext.request.contextPath}/auth/login" style="color:var(--primary);font-weight:600">Sign In</a>
      </p>
    </div>
  </div>
</div>
</body>
</html>
