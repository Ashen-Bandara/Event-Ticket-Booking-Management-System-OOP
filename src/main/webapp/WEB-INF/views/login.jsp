<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login — EventTick</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    body { background: linear-gradient(135deg, var(--dark) 0%, var(--dark2) 50%, #4C1D95 100%); min-height:100vh; }
    .auth-wrap {
      min-height: 100vh;
      display: flex; align-items: center; justify-content: center;
      padding: 2rem;
    }
    .auth-card {
      background: white; border-radius: 20px;
      box-shadow: 0 20px 60px rgba(0,0,0,0.3);
      width: 100%; max-width: 440px; overflow: hidden;
    }
    .auth-header {
      background: linear-gradient(135deg, var(--primary), var(--dark2));
      color: white; padding: 2.5rem 2rem; text-align: center;
    }
    .auth-logo { font-size: 2.5rem; margin-bottom: 0.5rem; }
    .auth-header h2 { font-size: 1.5rem; font-weight: 700; }
    .auth-header p { color: rgba(255,255,255,0.7); font-size: 0.875rem; margin-top: 0.25rem; }
    .auth-body { padding: 2rem; }
    .demo-creds {
      background: var(--primary-light);
      border-radius: 10px; padding: 1rem;
      margin-bottom: 1.5rem; font-size: 0.8rem;
    }
    .demo-creds strong { color: var(--primary-dark); display: block; margin-bottom: 0.4rem; }
    .demo-creds code { background: white; padding: 0.2rem 0.5rem; border-radius: 4px; }
  </style>
</head>
<body>
<div class="auth-wrap">
  <div class="auth-card">
    <div class="auth-header">
      <div class="auth-logo">🎟️</div>
      <h2>Welcome Back!</h2>
      <p>Sign in to your EventTick account</p>
    </div>
    <div class="auth-body">

      <!-- Demo credentials -->
      <div class="demo-creds">
        <strong>🧪 Demo Credentials:</strong>
        Customer: <code>kasun@gmail.com</code> / <code>kasun123</code><br>
        Admin: &nbsp;&nbsp;<code>admin@eventticket.com</code> / <code>admin123</code>
      </div>

      <c:if test="${not empty error}">
        <div class="alert alert-danger">❌ ${error}</div>
      </c:if>
      <c:if test="${not empty success}">
        <div class="alert alert-success">✅ ${success}</div>
      </c:if>

      <form method="post" action="${pageContext.request.contextPath}/auth/login">
        <div class="form-group">
          <label>Email Address</label>
          <input type="email" name="email" class="form-control" placeholder="your@email.com" required>
        </div>
        <div class="form-group">
          <label>Password</label>
          <input type="password" name="password" class="form-control" placeholder="Enter password" required>
        </div>
        <button type="submit" class="btn btn-primary btn-block btn-lg">Sign In →</button>
      </form>

      <p style="text-align:center;margin-top:1.25rem;font-size:0.875rem;color:var(--gray-600)">
        Don't have an account?
        <a href="${pageContext.request.contextPath}/auth/register" style="color:var(--primary);font-weight:600">Create Account</a>
      </p>
    </div>
  </div>
</div>
</body>
</html>
