<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- ✅ Bootstrap & Icons -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>

<style>
  body {
    font-family: 'Ubuntu', sans-serif;
  }
  header {
    background-color: black;
    color: white;
    min-height: 55px;
    display: flex;
    align-items: center;
    box-shadow: 0 2px 8px rgba(255,255,255,0.1);
  }
  .gold-gradient-text {
    background: linear-gradient(90deg, #FFD700, #FFC700, #FFB700);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    font-weight: 900;
    letter-spacing: 1.5px;
    text-transform: uppercase;
  }

  .neon-admin {
    color: #fff;
    text-shadow: 0 0 5px #00ffff, 0 0 10px #00ffff, 0 0 20px #00bcd4;
  }

  .neon-user {
    color: #b9ffb9;
    text-shadow: 0 0 5px #00ff00, 0 0 10px #00ff00, 0 0 20px #009900;
  }

  .profile-dropdown {
    position: relative;
  }

  .profile-dropdown .dropdown-menu {
    display: none;
    opacity: 0;
    transition: opacity 0.3s ease-in-out;
    position: absolute;
    top: 100%;
    right: 0;
  }

  .profile-dropdown:hover .dropdown-menu,
  .profile-dropdown:focus-within .dropdown-menu {
    display: block;
    opacity: 1;
  }

  /* 🔔 Notification Bell */
  #notificationsDropdown {
    color: white;
    text-decoration: none;
    position: relative;
  }

  #notificationsDropdown:hover {
    color: #00ffff;
  }

  .badge-notification {
    position: absolute;
    top: 0;
    right: -8px;
    background: red;
    color: white;
    font-size: 12px;
    border-radius: 50%;
    padding: 3px 6px;
  }

  #notificationList .dropdown-item {
    white-space: normal;
    line-height: 1.2;
  }
</style>

<header class="sticky-top border-bottom py-2 bg-dark text-white">
  <div class="container-fluid d-flex flex-wrap justify-content-between align-items-center">

    <!-- ✅ Logo -->
    <div class="d-flex align-items-center">
      <img src="images/final project Icon.png" alt="Logo" height="45" width="65">
    </div>

    <!-- ✅ Title -->
    <div class="mx-auto text-center fw-bold fs-5 gold-gradient-text">LAPLINK</div>

    <!-- ✅ Right Section -->
    <div class="d-flex gap-4 align-items-center">

      <!-- 🔔 Notification Bell (Admin only) -->
      <c:if test="${sessionScope.userRole eq 'ADMIN'}">
        <div class="nav-item dropdown">
          <a class="nav-link position-relative" href="${pageContext.request.contextPath}/notifications"
             id="notificationsDropdown" role="button" title="Pending Approvals">
            <i class="bi bi-bell fs-4"></i>
            <span id="pendingCount" class="badge-notification">0</span>
          </a>
        </div>
      </c:if>

      <!-- ✅ Profile Dropdown -->
      <c:if test="${not empty sessionScope.userRole}">
        <div class="d-flex align-items-center fw-bold gap-2 profile-dropdown">
          <c:if test="${not empty sessionScope.profileImage}">
            <img src="getImage/${sessionScope.profileImage}" alt="Profile"
                 class="rounded-circle border border-light"
                 width="45" height="45" style="object-fit: cover;">
          </c:if>

          <button class="btn btn-dark fw-bold p-0 border-0 dropdown-toggle"
                  type="button" id="profileDropdown" style="background: none;">
            <c:choose>
              <c:when test="${sessionScope.userRole eq 'ADMIN'}">
                <span class="neon-admin">${sessionScope.displayName} (Admin)</span>
              </c:when>
              <c:when test="${sessionScope.userRole eq 'USER'}">
                <span class="neon-user">${sessionScope.displayName} (User)</span>
              </c:when>
              <c:otherwise>
                <span class="neon">${sessionScope.displayName}</span>
              </c:otherwise>
            </c:choose>
          </button>

          <ul class="dropdown-menu dropdown-menu-end mt-2 shadow-lg rounded-3">
            <c:choose>
              <c:when test="${sessionScope.userRole eq 'ADMIN'}">
                <li><a class="dropdown-item" href="adminDashboard"><i class="bi bi-speedometer2 text-warning"></i> Dashboard</a></li>
                <li><a class="dropdown-item" href="addCustomer"><i class="bi bi-person-plus text-primary"></i> Add Customer</a></li>
                <li><a class="dropdown-item" href="viewProfile"><i class="bi bi-person-lines-fill text-success"></i> View Customers</a></li>
                <li><a class="dropdown-item" href="viewUsers"><i class="bi bi-people text-info"></i> View Users</a></li>
              </c:when>
              <c:when test="${sessionScope.userRole eq 'USER'}">
                <li><a class="dropdown-item" href="userDashboard"><i class="bi bi-speedometer text-info"></i> Dashboard</a></li>
                <li><a class="dropdown-item" href="viewProfile"><i class="bi bi-person-circle text-success"></i> View Profile</a></li>
              </c:when>
            </c:choose>
            <li><hr class="dropdown-divider"></li>
            <li><a class="dropdown-item text-danger" href="logout"><i class="bi bi-box-arrow-right"></i> Logout</a></li>
          </ul>
        </div>
      </c:if>

      <!-- ✅ When Not Logged In -->
      <c:if test="${empty sessionScope.userRole}">
        <c:choose>
          <c:when test="${param.buttons eq 'loginRegister' || pageContext.request.getParameter('buttons') eq 'loginRegister'}">
            <a href="login" class="btn btn-outline-primary btn-sm">Login</a>
          </c:when>
          <c:when test="${param.buttons eq 'main' || pageContext.request.getParameter('buttons') eq 'main'}">
            <a href="main" class="btn btn-outline-primary btn-sm">Home</a>
          </c:when>
        </c:choose>
      </c:if>

    </div>
  </div>
</header>

<!-- ✅ JS: Auto-refresh notification count -->
<c:if test="${sessionScope.userRole eq 'ADMIN'}">
<script>
  async function refreshPendingCount() {
    try {
      const basePath = "${pageContext.request.contextPath}";
      const response = await axios.post(basePath + "/notification-count");
      const count = response.data || "0";
      document.getElementById("pendingCount").textContent = count;
    } catch (error) {
      console.error("Error updating notification count:", error);
      document.getElementById("pendingCount").textContent = "0";
    }
  }

  // Load immediately + every 5 seconds
  refreshPendingCount();
  setInterval(refreshPendingCount, 5000);
</script>
</c:if>

<!-- 🧾 Purchase Details Modal -->
<div class="modal fade" id="purchaseModal" tabindex="-1" aria-labelledby="purchaseModalLabel" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered modal-lg">
    <div class="modal-content">
      <div class="modal-header bg-dark text-white">
        <h5 class="modal-title" id="purchaseModalLabel"><i class="bi bi-receipt"></i> Purchase Details</h5>
        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
      </div>
      <div class="modal-body">
        <table class="table table-bordered">
          <tbody>
            <tr><th>Customer</th><td id="modalCustomer"></td></tr>
            <tr><th>Item</th><td id="modalItemName"></td></tr>
            <tr><th>Make</th><td id="modalMake"></td></tr>
            <tr><th>Model</th><td id="modalModel"></td></tr>
            <tr><th>Code</th><td id="modalCode"></td></tr>
            <tr><th>Price</th><td id="modalPrice"></td></tr>
            <tr><th>Due Date</th><td id="modalDue"></td></tr>
            <tr><th>Status</th><td id="modalStatus" class="fw-bold text-warning"></td></tr>
          </tbody>
        </table>
      </div>
      <div class="modal-footer">
        <button id="approveBtn" type="button" class="btn btn-success" onclick="handleApproval()"> Approve</button>
        <button id="rejectBtn" type="button" class="btn btn-danger" onclick="handleRejection()"> Reject</button>
      </div>
    </div>
  </div>
</div>
