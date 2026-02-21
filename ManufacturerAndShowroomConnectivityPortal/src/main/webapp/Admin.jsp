<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Admin Dashboard - LAPLINK</title>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

  <style>
    body { font-family: 'Ubuntu', sans-serif; background-color: #f2f2f2; }

    /* Full-page background */
    #Background-img {
        background: url('images/admin-background.jpg') no-repeat center center/cover;
        min-height: calc(100vh - 100px);
        width: 100%;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    /* Same overlay box style as index.jsp */
    .overlay-box {
        background: rgba(0, 0, 0, 0.55);
        padding: 40px;
        border-radius: 15px;
        text-align: center;
        color: white;
        width: 550px;
        max-width: 90%;
        box-shadow: 0 0 20px rgba(0,0,0,0.4);
    }

    .overlay-box h1 {
        font-size: 2.5rem;
        font-weight: bold;
        color: #FFD700;
        text-shadow: 0 0 12px rgba(255,215,0,0.8);
    }

    .overlay-box p {
        font-size: 1.2rem;
        margin-bottom: 20px;
    }

    /* Button styling (gold gradient) */
    .btn-admin {
        background: linear-gradient(90deg,#FFD700,#FFC700,#FFB700);
        border: none;
        font-weight: bold;
        color: black;
        padding: 10px 22px;
        border-radius: 25px;
        transition: 0.3s ease;
    }

    .btn-admin:hover {
        transform: scale(1.05);
    }
  </style>

  <link rel="icon" type="images/x-icon" href="images/projlogo.jpg">
</head>

<body>

<!-- Header Include -->
<jsp:include page="header.jsp">
  <jsp:param name="buttons" value="logout"/>
</jsp:include>

<!-- Background Section -->
<div id="Background-img">

    <div class="overlay-box">

        <h1>Welcome, <c:out value="${sessionScope.displayName}" default="Admin" /> 👋</h1>
        <p>You are logged in as <b>Admin</b>.</p>

    </div>

</div>

<!-- Footer Include -->
<jsp:include page="footer.jsp" />

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
