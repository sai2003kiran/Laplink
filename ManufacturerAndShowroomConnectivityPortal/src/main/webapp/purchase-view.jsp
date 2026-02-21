<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>All Purchase Orders</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .status-pending {
            color: #ffc107;
            font-weight: 600;
        }
        .status-approved {
            color: #198754;
            font-weight: 600;
        }
        .status-rejected {
            color: #dc3545;
            font-weight: 600;
        }
        .table thead th {
            background-color: #0d6efd;
            color: white;
            text-align: center;
        }
        .table td {
            text-align: center;
            vertical-align: middle;
        }
    </style>
</head>
<body>
<div class="container mt-5 p-4 shadow bg-white rounded-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3 class="text-primary">Purchase Orders</h3>
        <a href="addPurchase" class="btn btn-success">+ New Purchase</a>
    </div>

    <!-- ✅ Success or Error Message -->
    <c:if test="${not empty successMessage}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            ${successMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            ${errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <!-- ✅ Purchases Table -->
    <div class="table-responsive">
        <table class="table table-bordered table-hover align-middle">
            <thead>
            <tr>
                <th>#</th>
                <th>Voucher Type</th>
                <th>Customer</th>
                <th>Product Group</th>
                <th>Item</th>
                <th>Make</th>
                <th>Model</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Due Date</th>
                <th>Status</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="p" items="${purchases}" varStatus="status">
                <tr>
                    <td>${p.id}</td>
                    <td>${p.voucherType}</td>
                    <td>${p.customer.customerName}</td>
                    <td>${p.productGroup.productName}</td>
                    <td>${p.itemName}</td>
                    <td>${p.make}</td>
                    <td>${p.model}</td>
                    <td>₹ ${p.purchasePrice}</td>
                    <td>${p.openingBalance}</td>
                    <td>${p.orderDueDate}</td>
                    <td>
                        <c:choose>
                            <c:when test="${p.status == 'APPROVED'}">
                                <span class="status-approved">${p.status}</span><br>
                                    <form action="${pageContext.request.contextPath}/generateInvoice" method="get">
                                        <input type="hidden" name="id" value="${p.id}">
                                        <button type="submit" class="btn btn-sm btn-primary">Invoice</button>
                                    </form>
                            </c:when>

                            <c:when test="${p.status == 'PENDING'}">
                                <span class="status-pending">${p.status}</span>
                            </c:when>

                            <c:when test="${p.status == 'REJECTED'}">
                                <span class="status-rejected">${p.status}</span><br>
                                <a href="requestCorrection?id=${p.id}"
                                   class="btn btn-sm btn-success mt-1">Correction</a>
                            </c:when>

                            <c:otherwise>
                                <span>${p.status}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
                <p style="color:red;">DEBUG STATUS = ${p.status}</p>
            </c:forEach>
            <c:if test="${empty purchases}">
                <tr>
                    <td colspan="11" class="text-center text-muted">No purchase records found.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>

    <!-- ✅ Pagination Placeholder -->
    <div class="d-flex justify-content-between align-items-center mt-3">
        <span class="text-muted">Total Purchases: ${totalPurchases}</span>
        <nav>
            <ul class="pagination pagination-sm mb-0">
                <c:forEach var="i" begin="1" end="${totalPages}">
                    <li class="page-item ${i == currentPage ? 'active' : ''}">
                        <a class="page-link" href="?page=${i}&size=${pageSize}">${i}</a>
                    </li>
                </c:forEach>
            </ul>
        </nav>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
