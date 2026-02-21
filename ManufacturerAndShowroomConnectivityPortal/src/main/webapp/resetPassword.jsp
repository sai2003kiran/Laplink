<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Create New Password</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body { font-family: 'Ubuntu', sans-serif; }
    .login-card { width: 380px; }
    small.text-danger { font-size: 0.8rem; }
  </style>
  <link rel="icon" type="image/x-icon" href="./resources/image/Logo.png">
</head>

<body>
  <!-- Header -->
  <jsp:include page="header.jsp">
    <jsp:param name="buttons" value="home" />
  </jsp:include>

  <!-- Background -->
  <div id="Background-img"
    style="background-image: url('images/reset.png'); background-size: cover; min-height: calc(100vh - 100px);">
    <main class="container d-flex justify-content-center align-items-center" style="min-height: calc(100vh - 100px);">
      <div class="card shadow-lg p-4 login-card">
        <h3 class="text-center mb-3">Create New Password</h3>

        <!-- Reset Password Form -->
        <form id="resetPasswordForm" action="${pageContext.request.contextPath}/resetPassword" method="post">
          <!-- Email passed from verifyOtp -->
          <input type="hidden" name="emailOrPhone" value="${email}">

          <div class="mb-3">
            <label for="newPassword" class="form-label">New Password</label>
            <input type="password" class="form-control" id="newPassword" name="newPassword" required>
            <small id="newPasswordError" class="text-danger"></small>
          </div>

          <div class="mb-3">
            <label for="confirmPassword" class="form-label">Confirm New Password</label>
            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" required>
            <small id="confirmPasswordError" class="text-danger"></small>
          </div>

          <button type="submit" class="btn btn-primary w-100">Reset Password</button>
        </form>
      </div>
    </main>
  </div>

  <!-- Footer -->
  <jsp:include page="footer.jsp" />

  <script>
    const resetForm = document.getElementById("resetPasswordForm");
    const newPassword = document.getElementById("newPassword");
    const confirmPassword = document.getElementById("confirmPassword");
    const newPasswordError = document.getElementById("newPasswordError");
    const confirmPasswordError = document.getElementById("confirmPasswordError");

    resetForm.addEventListener("submit", function (e) {
      let valid = true;

      if (newPassword.value.length < 6) {
        newPasswordError.textContent = "Password must be at least 6 characters";
        valid = false;
      } else {
        newPasswordError.textContent = "";
      }

      if (newPassword.value !== confirmPassword.value) {
        confirmPasswordError.textContent = "Passwords do not match";
        valid = false;
      } else {
        confirmPasswordError.textContent = "";
      }

      if (!valid) {
        e.preventDefault();
      }
    });
  </script>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>