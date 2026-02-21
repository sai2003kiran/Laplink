<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>

<jsp:include page="/header.jsp" />

<!-- Google Font -->
<link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">


<style>

    /* ===================== PAGE BACKGROUND ===================== */
    .page-background {
        background: url('${pageContext.request.contextPath}/images/profiles-view-background.jpg')
        no-repeat center center fixed;
        background-size: cover;
        min-height: 100vh;
        padding-top: 10px !important;
        padding-bottom: 40px !important;
        font-family: 'Quicksand', sans-serif;
    }

    /* ===================== PAGE HEADING ===================== */
    .title-heading {
        text-align: center;
        font-size: 50px;
        font-weight: 900;
        letter-spacing: 0px;
        margin-bottom: 15px;

        /* Gradient text with border */
        background: linear-gradient(90deg, #FF4B4B, #FF1A1A, #CC0000);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;

        -webkit-text-stroke: 1.3px #3d0066;
        text-shadow: 0 0 10px rgba(166, 77, 255, 0.3);
    }

    /* ===================== TABLE WRAPPER ===================== */
    .table-wrapper {
        max-width: 70%;
        margin: 0 auto;
    }

    /* ===================== TABLE DESIGN ===================== */
    .table-custom thead th {
        background: #1abc9c !important;
        color: white !important;
        text-align: center;
        font-weight: 600;
    }

    .table-custom tbody td {
        vertical-align: middle;
        text-align: center;
    }

    /* ===================== ACTION BUTTONS ===================== */

    .action-btn {
        width: 38px;
        height: 38px;
        border-radius: 8px;
        display: inline-flex;
        justify-content: center;
        align-items: center;
        padding: 0;
        margin: 0 2px;
        font-size: 16px;
        transition: 0.2s ease-in-out;
    }

    /* View Button */
    .btn-view {
        background-color: #1abc9c;
        color: white;
    }
    .btn-view:hover {
        background-color: #16a085;
        transform: translateY(-2px);
    }

    /* Edit Button */
    .btn-edit {
        background-color: #217dbb;
        color: white;
    }
    .btn-edit:hover {
        background-color: #1b6392;
        transform: translateY(-2px);
    }

    /* Delete Button */
    .btn-delete {
        background-color: #e74c3c;
        color: white;
    }
    .btn-delete:hover {
        background-color: #c0392b;
        transform: translateY(-2px);
    }

    /* ===================== PAGINATION ===================== */
    .pagination .page-link {
        color: #1abc9c;
        font-weight: 600;
    }

    .pagination .page-item.active .page-link {
        background-color: #1abc9c;
        border-color: #16a085;
        color: white;
    }

    .pagination .page-item.disabled .page-link {
        color: #999;
        background-color: #f1f1f1;
    }

    /* ===================== FOOTER COUNTER ===================== */
    .footer-count {
        font-size: 18px;
        font-weight: 700;
        letter-spacing: 1px;
        margin-top: 15px;

        color: #FFFFFF;
        text-shadow:
            0 0 6px rgba(255, 255, 255, 0.6),
            0 0 12px rgba(255, 255, 255, 0.5),
            0 0 18px rgba(255, 255, 255, 0.3);
    }

</style>

<script>
    // Auto-hide success message after 3 seconds
    setTimeout(function () {
        let msg = document.getElementById("successMsg");
        if (msg) {
            msg.style.transition = "opacity 1s ease";
            msg.style.opacity = "0";
            setTimeout(() => msg.style.display = "none", 1000);
        }
    }, 3000);
</script>

<!-- ===================== PAGE CONTENT ===================== -->

<div class="page-background">
    <div class="container">

        <!-- Heading -->
        <h2 class="title-heading">
            <i class="fa-solid fa-users"></i> Registered Customers
        </h2>

        <!-- Success Message -->
        <c:if test="${not empty successMessage}">
            <div id="successMsg" class="alert alert-success text-center">
                ${successMessage}
            </div>
        </c:if>

        <!-- TABLE -->
        <div class="table-wrapper">
            <table class="table table-striped table-bordered table-hover table-custom">
                <thead>
                <tr>
                    <th>Customer Name</th>
                    <th>Type</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th style="width: 180px;">Actions</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach var="customer" items="${listOfCustomers}">
                    <tr>
                        <td>${customer.customerName}</td>
                        <td>${customer.customerType}</td>
                        <td>${customer.email}</td>
                        <td>${customer.phoneNumber}</td>

                         <td>
                             <!-- VIEW -->
                             <a href="getCustomerProfile?id=${customer.id}"
                                class="action-btn btn-view"
                                title="View">
                                 <i class="fa-solid fa-eye"></i>
                             </a>

                             <!-- EDIT -->
                             <a href="editCustomer?id=${customer.id}"
                                class="action-btn btn-edit"
                                title="Edit">
                                 <i class="fa-solid fa-pen-to-square"></i>
                             </a>

                             <!-- DELETE -->
                             <a href="deleteCustomer?id=${customer.id}&page=${currentPage}&size=10"
                                class="action-btn btn-delete"
                                title="Delete"
                                onclick="return confirm('Are you sure you want to delete this customer?');">
                                 <i class="fa-solid fa-trash"></i>
                             </a>
                         </td>

                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- PAGINATION -->
        <c:if test="${totalPages > 1}">
            <nav aria-label="Page navigation">
                <ul class="pagination justify-content-center">

                    <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                        <a class="page-link" href="viewProfile?page=${currentPage - 1}&size=10">&laquo; Prev</a>
                    </li>

                    <c:forEach var="i" begin="1" end="${totalPages}">
                        <li class="page-item ${i == currentPage ? 'active' : ''}">
                            <a class="page-link" href="viewProfile?page=${i}&size=10">${i}</a>
                        </li>
                    </c:forEach>

                    <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                        <a class="page-link" href="viewProfile?page=${currentPage + 1}&size=10">Next &raquo;</a>
                    </li>

                </ul>
            </nav>
        </c:if>

        <!-- FOOTER COUNTER -->
        <div class="text-center">
            <p class="footer-count">
                Showing ${startIndex} – ${endIndex} of ${totalCustomers} customers
            </p>
        </div>

    </div>
</div>

<jsp:include page="/footer.jsp" />