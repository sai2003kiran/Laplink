<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Pending Purchase Approvals</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
            body {
                background: url('./images/Notifications.png') no-repeat center center fixed;
                background-size: cover;
                padding-bottom: 40px;
            }

            /* Optional slight backdrop blur effect */
            .container {
                background: rgba(255, 255, 255, 0.88);
                padding: 20px;
                border-radius: 10px;
                margin-top: 30px;
            }
        </style>
</head>
<body>
<jsp:include page="header.jsp" />

<div class="container mt-4">
    <h4>Pending Purchase Requests</h4>

    <table class="table table-bordered">
        <thead>
            <tr>
                <th>ID</th>
                <th>Customer</th>
                <th>Product</th>
                <th>Model</th>
                <th>Price</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
        <c:forEach var="order" items="${pendingOrders}">
            <tr>
                <td>${order.id}</td>
                <td>${order.customer.customerName}</td>
                <td>${order.itemName}</td>
                <td>${order.model}</td>
                <td>${order.purchasePrice}</td>
                <td>
                    <form action="approvePurchase" method="post" style="display:inline;">
                        <input type="hidden" name="id" value="${order.id}" />
                        <button type="submit" class="btn btn-success btn-sm">Approve</button>
                    </form>

                    <form action="rejectPurchase" method="post" style="display:inline;">
                        <input type="hidden" name="id" value="${order.id}" />
                        <button type="submit" class="btn btn-danger btn-sm">Reject</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
<jsp:include page="footer.jsp" />
</body>
</html>
