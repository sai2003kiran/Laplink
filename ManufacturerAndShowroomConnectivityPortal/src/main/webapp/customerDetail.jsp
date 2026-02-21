<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>

<jsp:include page="/header.jsp" />

<!-- Fonts + Icons -->
<link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<style>

    /* ===================== PAGE BACKGROUND ===================== */
    .page-background {
        background: url('${pageContext.request.contextPath}/images/customerdetails.jpg')
        no-repeat center center fixed;
        background-size: cover;
        min-height: 100vh;
        padding-top: 5px !important;
        padding-bottom: 60px !important;
        font-family: 'Quicksand', sans-serif;
    }

    /* ===================== TITLE HEADING (MATCHED THEME) ===================== */
    .title-heading {
        text-align: center;
        font-size: 50px;
        font-weight: 900;
        margin-bottom: 15px;

        background: linear-gradient(90deg, #FF4B4B, #FF1A1A, #CC0000);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;

        -webkit-text-stroke: 1.3px #3d0066;
        text-shadow: 0 0 10px rgba(166, 77, 255, 0.3);
    }

    /* ===================== PROFILE CARD ===================== */
    .profile-card {
        background: rgba(255, 255, 255, 0.92);
        border-radius: 15px;
        padding: 30px 40px;
        max-width: 500px;      /* FIXED width */
        margin: 0 auto;
        box-shadow: 0 5px 18px rgba(0,0,0,0.25);
        backdrop-filter: blur(4px);
    }

    .detail {
        font-size: 16px;
        padding: 10px 0;
        border-bottom: 1px solid rgba(0,0,0,0.1);
        display: flex;
        justify-content: space-between;
        gap: 16px;
    }

    .label {
        font-weight: 700;
        color: #2c3e50;
    }

    .value {
        color: #34495e;
        font-weight: 600;
        text-align: right;
    }

    /* ===================== BACK BUTTON ===================== */
    .btn-back {
        background: linear-gradient(90deg, #217dbb, #3498db);
        color: white;
        padding: 10px 22px;
        border-radius: 10px;
        text-decoration: none;
        font-weight: 700;
        display: inline-flex;
        align-items: center;
        gap: 8px;
        transition: 0.3s ease-in-out;
        margin-top: 25px;
    }

    .btn-back:hover {
        background: linear-gradient(90deg, #1b6392, #217dbb);
        transform: translateY(-2px);
        box-shadow: 0 4px 10px rgba(33,125,187,0.45);
        color: #fff;
    }

</style>

<!-- ===================== PAGE CONTENT ===================== -->

<div class="page-background">
    <div class="container">

        <!-- MATCHED PAGE HEADING -->
        <h2 class="title-heading">
            <i class="fa-solid fa-user"></i> Customer Details
        </h2>

        <!-- PROFILE CARD -->
        <div class="profile-card">

            <div class="detail">
                <span class="label">Customer Name:</span>
                <span class="value">${customer.customerName}</span>
            </div>

            <div class="detail">
                <span class="label">Type:</span>
                <span class="value">${customer.customerType}</span>
            </div>

            <div class="detail">
                <span class="label">Email:</span>
                <span class="value">${customer.email}</span>
            </div>

            <div class="detail">
                <span class="label">Phone:</span>
                <span class="value">${customer.phoneNumber}</span>
            </div>

            <div class="detail">
                <span class="label">GST Number:</span>
                <span class="value">${customer.gstNumber}</span>
            </div>

            <div class="detail">
                <span class="label">Country:</span>
                <span class="value">${customer.country}</span>
            </div>

            <div class="detail">
                <span class="label">State:</span>
                <span class="value">${customer.state}</span>
            </div>

            <div class="detail">
                <span class="label">City:</span>
                <span class="value">${customer.city}</span>
            </div>

            <div class="detail">
                <span class="label">Pincode:</span>
                <span class="value">${customer.pincode}</span>
            </div>

            <div class="detail">
                <span class="label">Billing Address:</span>
                <span class="value">${customer.billingAddress}</span>
            </div>

            <div class="detail">
                <span class="label">Shipping Address:</span>
                <span class="value">${customer.shippingAddress}</span>
            </div>

            <div class="detail">
                <span class="label">Payment Mode:</span>
                <span class="value">${customer.paymentMode}</span>
            </div>

            <!-- Back Button -->
            <a href="viewProfile" class="btn-back">
                <i class="fa-solid fa-arrow-left"></i> Back to Customers
            </a>

        </div>

    </div>
</div>

<jsp:include page="/footer.jsp" />
