<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>User Dashboard - LAPLINK</title>
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
     <style>
         /* Full page background cover */
         #Background-img {
             background: url('images/user-background.jpg') no-repeat center center;
             background-size: cover;
             min-height: calc(100vh - 100px);
             width: 100%;
             display: flex;
             justify-content: center;
             align-items: center;
         }

         /* Center box styling (index.jsp) */
         .overlay-box {
             background: rgba(0, 0, 0, 0.5);
             padding: 40px;
             border-radius: 15px;
             text-align: center;
             color: white;
             box-shadow: 0 0 20px rgba(0, 0, 0, 0.4);
             width: 550px;
             max-width: 90%; /* responsive */
         }

         .overlay-box h1 {
             font-size: 2.5rem;
             font-weight: bold;
             color: #FFD700;
             text-shadow: 0 0 10px rgba(255, 215, 0, 0.8);
         }

         .btn-shop {
             background: linear-gradient(90deg, #FFD700, #FFC700, #FFB700);
             color: black;
             font-weight: bold;
             border: none;
             border-radius: 25px;
             padding: 10px 25px;
             transition: 0.3s;
         }

         .btn-shop:hover {
             background: linear-gradient(90deg, #FFB700, #FFD700);
             transform: scale(1.05);
         }

         /* Dropdown must be visible */
         .btn-group {
             position: relative;
             z-index: 9999;
         }

         .dropdown-menu {
             background: #fff;
             border: 2px solid #FFD700;
             border-radius: 10px;
             z-index: 99999;
         }
     </style>
  <link rel="icon" type="images/x-icon" href="images/projlogo.jpg">
</head>

<body>

  <jsp:include page="header.jsp">
    <jsp:param name="buttons" value="logout"/>
  </jsp:include>
<!-- Background Section -->
<div id="Background-img" style="background-image: url('images/user-background.jpg');">
  <div class="col-12 col-md-8 col-lg-6 text-center">

    <main class="container d-flex justify-content-center align-items-center" style="min-height:80vh;">

      <!-- ⭐ Overlay Box from index.jsp -->
      <div class="overlay-box" style="width:550px; overflow:visible !important;">

        <h1 style="font-size:2.2rem;">Welcome,
          <c:out value="${sessionScope.displayName}" default="User" /> 👋
        </h1>

        <p class="lead">You are logged in as a <b>User</b>.</p>

        <div class="mt-4">

          <!-- ⭐ WORKING ORDERS DROPDOWN -->
          <div class="btn-group mx-2" style="position:relative; z-index:9999;">
            <button type="button"
                    class="btn btn-shop dropdown-toggle"
                    data-bs-toggle="dropdown" aria-expanded="false">
              <i class="fa-solid fa-box-open me-2"></i> Orders
            </button>

            <ul class="dropdown-menu"
                style="background:#fff; border:2px solid #FFD700; border-radius:10px; z-index:99999;">

              <li>
                <a class="dropdown-item" href="viewSales">
                  <i class="fa-solid fa-cart-shopping me-2 text-success"></i> Sales
                </a>
              </li>

              <li>
                <a class="dropdown-item" href="addPurchase">
                  <i class="fa-solid fa-truck-fast me-2 text-info"></i> Purchases
                </a>
              </li>

            </ul>
          </div>

          <!-- Buttons -->
          <a href="profile" class="btn btn-secondary mx-2">My Profile</a>
          <a href="logout" class="btn btn-danger mx-2">Logout</a>

        </div>

      </div>
      <!-- END overlay-box -->

    </main>
  </div>
</div>


  <!-- ✅ Footer Include -->
      <jsp:include page="footer.jsp" />

</body>
</html>
