<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Forgot Password</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
  <style>
    body {
      font-family: 'Ubuntu', sans-serif;
    }

    .login-card {
      width: 380px;
    }

    small.text-danger {
      font-size: 0.8rem;
    }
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
    style="background-image: url('images/forgot-password-background.jpg'); background-size: cover; min-height: calc(100vh - 100px);">
    <main class="container d-flex justify-content-center align-items-center" style="min-height: calc(100vh - 100px);">
      <div class="card shadow-lg p-4 login-card">
        <h3 class="text-center mb-3">Reset Password</h3>
        <!-- ✅ Form 1: Enter Email + Send OTP -->
        <form id="sendOtpForm" method="post" action="SendOtp">
          <div class="mb-3">
            <label for="emailInput" class="form-label">Enter Email</label>
            <input type="email" class="form-control" id="emailInput" name="email" required>
            <small id="emailError" class="text-danger">${noEmailError}</small>
          </div>
          <div class="d-grid">
            <button type="submit" id="sendOtpBtn" class="btn btn-primary">Send OTP</button>
          </div>
        </form>

        <!-- ✅ Form 2: Submit normally (no JS redirect) -->
        <form id="verifyOtpForm" method="post" action="verifyOtp" style="display:none;">
          <input type="hidden" name="email" id="displayEmail" value="${email}">

          <div class="mb-3">
            <label for="otpInput" class="form-label">Enter OTP</label>
            <input type="text" class="form-control" id="otpInput" name="otp" maxlength="6" required>
            <c:if test="${not empty misMatchError}">
              <small id="otpError" class="text-danger">${misMatchError}</small>
            </c:if>
          </div>

          <div class="d-grid">
            <button type="submit" id="verifyOtpBtn" class="btn btn-success">Verify OTP</button>
          </div>
        </form>
      </div>
    </main>
  </div>

  <!-- Footer -->
  <jsp:include page="footer.jsp" />

  <!-- ✅ Script -->
  <script>
  const sendOtpForm = document.getElementById("sendOtpForm");
  const verifyOtpForm = document.getElementById("verifyOtpForm");
  const emailInput = document.getElementById("emailInput");
  const displayEmail = document.getElementById("displayEmail");
  const emailError = document.getElementById("emailError");
  const emailRegex = /^[A-Za-z0-9+_.-]+@(.+)$/;

  // Send OTP dynamically
  sendOtpForm.addEventListener("submit", async function(e) {
    e.preventDefault();
    const emailValue = emailInput.value.trim();

    if (!emailRegex.test(emailValue)) {
      emailError.textContent = "Enter a valid email";
      return;
    }

    const formData = new URLSearchParams();
    formData.append("email", emailValue);

    try {
      const response = await axios.post("SendOtp", formData);
      console.log("OTP sent response:", response.data);

      // ✅ Show OTP form
      sendOtpForm.style.display = "none";
      verifyOtpForm.style.display = "block";
      displayEmail.value = emailValue;
    } catch (err) {
      console.error("Send OTP error:", err);
      emailError.textContent = "Server error, try again later.";
    }
  });
  </script>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>