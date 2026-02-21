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
        background: url('${pageContext.request.contextPath}/images/customer-details-background.jpg')
        no-repeat center center fixed;
        background-size: cover;
        min-height: 100vh;
        padding-top: 10px !important;
        padding-bottom: 80px !important; /* Extra spacing for footer */
        font-family: 'Quicksand', sans-serif;
    }

    /* ===================== HEADING (OUTSIDE CARD) ===================== */
    .title-heading {
        text-align: center;
        font-size: 48px;
        font-weight: 800;
        margin-bottom: 25px;

        background: linear-gradient(90deg, #FF4B4B, #FF1A1A, #CC0000);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;

        -webkit-text-stroke: 1.3px #3d0066;
        text-shadow: 0 0 10px rgba(166, 77, 255, 0.3);
    }

    /* ===================== FORM CARD ===================== */
    .form-card {
        max-width: 550px;
        background: rgba(255, 255, 255, 0.92);
        padding: 28px;
        border-radius: 15px;
        box-shadow: 0 5px 18px rgba(0,0,0,0.25);
        margin: 0 auto;
        backdrop-filter: blur(4px);
    }

    .form-label {
        font-weight: 600;
        color: #444;
    }

    /* ===================== PURPLE BUTTON ===================== */
    .btn-purple {
        background: linear-gradient(90deg, #8A2BE2, #A64DFF);
        color: white;
        font-weight: 600;
        border: none;
        transition: 0.25s ease-in-out;
    }
    .btn-purple:hover {
        background: linear-gradient(90deg, #7A1ED0, #8A2BE2);
        transform: translateY(-2px);
        box-shadow: 0px 4px 10px rgba(138, 43, 226, 0.35);
    }

</style>

<div class="page-background">
    <div class="container">

        <!-- ===================== HEADING OUTSIDE THE CARD ===================== -->
        <h2 class="title-heading">
            <i class="fa-solid fa-user-pen"></i> Edit Customer
        </h2>

        <!-- ===================== FORM CARD ===================== -->
        <div class="form-card">

            <form action="updateCustomer" method="post">
                <input type="hidden" name="id" value="${customer.id}" />

                <div class="row g-3">

                    <div class="col-md-6">
                        <label class="form-label">Customer Name</label>
                        <input type="text" name="customerName" class="form-control"
                               value="${customer.customerName}" required />
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Customer Type</label>
                        <select name="customerType" class="form-select">
                            <option value="Creditor" ${customer.customerType == 'Creditor' ? 'selected' : ''}>Creditor</option>
                            <option value="Debitor" ${customer.customerType == 'Debitor' ? 'selected' : ''}>Debitor</option>
                        </select>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Email</label>
                        <input type="email" name="email" class="form-control"
                               value="${customer.email}" required />
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Phone Number</label>
                        <input type="text" name="phoneNumber" class="form-control"
                               value="${customer.phoneNumber}" required />
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">GST Number</label>
                        <input type="text" name="gstNumber" class="form-control"
                               value="${customer.gstNumber}" />
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Payment Mode</label>
                        <select name="paymentMode" class="form-select">
                            <option value="">Select Mode</option>
                            <option value="Cash"  ${customer.paymentMode == 'Cash'  ? 'selected' : ''}>Cash</option>
                            <option value="Card"  ${customer.paymentMode == 'Card'  ? 'selected' : ''}>Card</option>
                            <option value="UPI"   ${customer.paymentMode == 'UPI'   ? 'selected' : ''}>UPI</option>
                        </select>
                    </div>

                    <div class="col-md-4">
                        <label class="form-label">Country</label>
                        <input type="text" name="country" class="form-control"
                               value="${customer.country}" />
                    </div>

                    <div class="col-md-4">
                        <label class="form-label">State</label>
                        <input type="text" name="state" class="form-control"
                               value="${customer.state}" />
                    </div>

                    <div class="col-md-4">
                        <label class="form-label">City</label>
                        <input type="text" name="city" class="form-control"
                               value="${customer.city}" />
                    </div>

                    <div class="col-md-4">
                        <label class="form-label">Pincode</label>
                        <input type="text" name="pincode" class="form-control"
                               value="${customer.pincode}" />
                    </div>

                    <div class="col-md-8">
                        <label class="form-label">Billing Address</label>
                        <textarea class="form-control" name="billingAddress" rows="2">${customer.billingAddress}</textarea>
                    </div>

                    <div class="col-md-12">
                        <label class="form-label">Shipping Address</label>
                        <textarea class="form-control" name="shippingAddress" rows="2">${customer.shippingAddress}</textarea>
                    </div>

                    <!-- Buttons -->
                    <div class="col-12 text-center mt-3 mb-2">
                        <button type="submit" class="btn btn-purple px-4">
                            <i class="fa-solid fa-save"></i> Update Customer
                        </button>

                        <a href="viewProfile" class="btn btn-secondary ms-2">
                            <i class="fa-solid fa-arrow-left"></i> Cancel
                        </a>
                    </div>

                </div>
            </form>

        </div>

        <!-- Extra spacing before footer -->
        <div style="height: 40px;"></div>

    </div>
</div>

<jsp:include page="/footer.jsp" />
