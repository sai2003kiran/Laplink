<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>

<html>
<head>
  <title>Purchase Form</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

  <style>
      /* Background image */
      body {
          background: url('./images/purchase.view.jpg') no-repeat center center fixed;
          background-size: cover;
          min-height: 100vh;
          margin: 0;
          padding: 0;
      }
      /* Space reserved for header & footer */
      .content-wrapper {
          padding-top: 60px;   /* space below header */
          padding-bottom: 120px; /* space above footer */
      }

      @keyframes pop {
          0% { transform: scale(0); opacity: 0; }
          100% { transform: scale(1); opacity: 1; }
      }
  </style>
</head>

<body>

<!-- HEADER -->
<jsp:include page="header.jsp" />

<!-- CONTENT WRAPPER PROVIDES PROPER SPACING -->
<div class="content-wrapper">

    <div class="container p-4 shadow bg-white rounded" style="max-width: 500px;">
        <h3 class="text-center mb-4 text-primary">Purchase Order Form</h3>

        <form action="savePurchase" method="post" enctype="application/x-www-form-urlencoded">

            <div class="mb-3">
                <label>Voucher Type</label>
                <select name="voucherType" class="form-select">
                    <option value="Sales">Sales</option>
                    <option value="Purchase" selected>Purchase</option>
                </select>
            </div>

            <div class="mb-3">
                <label>Customer Name</label>
                <select name="customerId" class="form-select" required>
                    <c:forEach var="c" items="${customers}">
                        <option value="${c.id}">${c.customerName}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="mb-3">
                <label>Product Group Name</label>
                <select name="productGroupId" class="form-select" required>
                    <c:forEach var="pg" items="${productGroups}">
                        <option value="${pg.id}">${pg.productName}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="row">
                <div class="col-md-4">
                    <label>Make</label>
                    <input name="make" class="form-control" required>
                </div>
                <div class="col-md-4">
                    <label>Model</label>
                    <input name="model" class="form-control" required>
                </div>
                <div class="col-md-4">
                    <label>Product Code</label>
                    <input name="productCode" class="form-control">
                </div>
            </div>

            <div class="mb-3 mt-3">
                <label>Item Name</label>
                <input name="itemName" class="form-control" required>
            </div>

            <div class="row">
                <div class="col-md-4">
                    <label>Opening Value</label>
                    <input type="number" name="openingValue" value="1000" class="form-control" required>
                </div>
                <div class="col-md-4">
                    <label>Opening Balance</label>
                    <input type="number" name="openingBalance" value="5" class="form-control" required>
                </div>
                <div class="col-md-4">
                    <label>Purchase Price</label>
                    <input type="number" name="purchasePrice" value="1000" class="form-control" required>
                </div>
            </div>

            <div class="mb-3 mt-3">
                <label>Order Due Date</label>
                <input type="date" name="orderDueDate" class="form-control" required>
            </div>

            <button type="button" class="btn btn-primary w-100" data-bs-toggle="modal" data-bs-target="#confirmPopup">
                Order
            </button>

            <!-- CONFIRM POPUP -->
            <div class="modal fade" id="confirmPopup" tabindex="-1">
                <div class="modal-dialog modal-dialog-centered">
                    <div class="modal-content">
                        <div class="modal-header"><h5>Confirm Purchase (Pending)</h5></div>
                        <div class="modal-body">
                            <p><b>Price:</b> <span id="priceDisplay"></span></p>
                            <p><b>Quantity:</b> <span id="qtyDisplay"></span></p>
                            <p class="text-warning">Status will be <b>PENDING</b></p>
                        </div>
                        <div class="modal-footer">
                            <button type="submit" class="btn btn-success">Confirm & Save</button>
                            <button class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        </div>
                    </div>
                </div>
            </div>

        </form>
    </div>

</div>

<!-- FOOTER -->
<jsp:include page="footer.jsp" />

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
document.getElementById("confirmPopup").addEventListener("show.bs.modal", function() {
    document.getElementById("priceDisplay").innerText = document.querySelector("[name='purchasePrice']").value;
    document.getElementById("qtyDisplay").innerText = document.querySelector("[name='openingBalance']").value;
});
</script>

<!-- SUCCESS POPUP -->
<c:if test="${not empty message}">
<div class="modal fade" id="successPopup" tabindex="-1">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">

      <div class="modal-header bg-success text-white">
        <h5 class="modal-title">Success</h5>
      </div>

      <div class="modal-body text-center">
        <div style="font-size:50px; color:#28a745; animation: pop 0.5s ease-out;">✔</div>
        <h4 class="text-success mt-3">${message}</h4>
        <small class="text-muted">Redirecting…</small>
      </div>

    </div>
  </div>
</div>
</c:if>

<script>
<c:if test="${not empty message}">
    var successModal = new bootstrap.Modal(document.getElementById('successPopup'));
    successModal.show();

    setTimeout(() => {
        successModal.hide();
        window.location.href = "User.jsp";
    }, 3000);
</c:if>
</script>

</body>
</html>
