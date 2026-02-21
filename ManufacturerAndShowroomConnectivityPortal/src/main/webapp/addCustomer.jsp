<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Customer</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <link rel="icon" type="image/x-icon" href="./resources/image/Logo.png">

     <!-- Quicksand Font Added -->
        <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@600;700&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

        <style>
            body {
                background: url('./images/customer-details-background 1.jpg') no-repeat center center fixed;
                background-size: cover;
            }

            .form-container {
                max-width: 500px;
                width: 100%;
                background-color: rgba(255, 255, 255, 0.95);
                border-radius: 10px;
                padding: 25px;
                box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
            }

            /* Add Customer Premium Heading Style */
            .title-heading {
                text-align: center;
                font-size: 50px;
                font-weight: 900;
                margin-bottom: 10px;
                margin-top: 5px;
                font-family: 'Quicksand', sans-serif;

                background: linear-gradient(90deg, #FF4B4B, #FF1A1A, #CC0000);
                -webkit-background-clip: text;
                -webkit-text-fill-color: transparent;

                -webkit-text-stroke: 1.3px #3d0066;

                text-shadow:
                    0 0 10px rgba(166, 77, 255, 0.4),
                    0 0 20px rgba(255, 0, 0, 0.35);
            }


            /* Change Add Customer heading font to Quicksand */
            .add-heading {
                font-family: 'Quicksand', sans-serif !important;
                font-weight: 700;
                font-size: 32px;
            }
        </style>
    </head>

<body class="d-flex flex-column min-vh-100">

    <jsp:include page="header.jsp">
        <jsp:param name="buttons" value="home,customers" />
    </jsp:include>

    <main class="container my-2 flex-fill">

        <h2 class="title-heading">
            <i class="fa-solid fa-user-plus"></i> Add Customer
        </h2>



        <form action="<c:url value='/saveCustomer' />" method="post" id="customerForm" class="form-container mx-auto">
            <!-- Success / Error -->
            <c:if test="${not empty successMessage}">
                <div class="alert alert-success">${successMessage}</div>
            </c:if>
            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger">${errorMessage}</div>
            </c:if>

            <!-- Customer Name -->
            <div class="mb-3">
                <label>Customer Name</label>
                <input type="text" class="form-control" id="customerName" name="customerName"
                       placeholder="Enter Customer Name" onchange="validateName(); validateForm()">
                <span id="nameError" class="text-danger"></span>
            </div>

            <!-- Customer Type -->
            <div class="mb-3">
                <label>Customer Type</label>
                <select class="form-select" id="customerType" name="customerType" onchange="validateType(); validateForm()">
                    <option value="">Select Type</option>
                    <option value="Creditor">Creditor</option>
                    <option value="Debitor">Debitor</option>
                </select>
                <span id="typeError" class="text-danger"></span>
            </div>

            <!-- Email -->
            <div class="mb-3">
                <label>Email</label>
                <input type="email" class="form-control" id="email" name="email"
                       placeholder="example@email.com" onchange="validateEmail(); validateForm()">
                <span id="emailError" class="text-danger"></span>
            </div>

            <!-- Phone -->
            <div class="mb-3">
                <label>Phone Number</label>
                <input type="text" class="form-control" id="phoneNumber" name="phoneNumber"
                       placeholder="Enter 10-digit number" onchange="validatePhone(); validateForm()">
                <span id="phoneError" class="text-danger"></span>
            </div>

            <!-- GST -->
            <div class="mb-3">
                <label>GST Number</label>
                <input type="text" class="form-control" id="gstNumber" name="gstNumber"
                       placeholder="Enter GST Number" onchange="validateGst(); validateForm()">
                <span id="gstError" class="text-danger"></span>
            </div>

            <!-- Country / State -->
            <div class="row mb-3">
                <div class="col">
                    <label>Country</label>
                    <input type="text" class="form-control" id="country" name="country" value="India" readonly>
                </div>
                <div class="col">
                    <label>State</label>
                    <select id="stateSelect" class="form-select" name="state" onchange="validateState(); validateForm()">
                        <option value="">Select State</option>
                    </select>
                    <span id="stateError" class="text-danger"></span>
                </div>
            </div>

            <!-- City / Pincode -->
            <div class="row mb-3">
                <div class="col">
                    <label>City</label>
                    <select id="citySelect" class="form-select" name="city" onchange="validateCity(); validateForm()">
                        <option value="">Select City</option>
                    </select>
                    <span id="cityError" class="text-danger"></span>
                </div>
                <div class="col">
                    <label>Pincode</label>
                    <input type="text" class="form-control" id="pincode" name="pincode"
                           placeholder="Enter Pincode" onchange="validatePincode(); validateForm()">
                    <span id="pincodeError" class="text-danger"></span>
                </div>
            </div>

            <!-- Billing Address -->
            <div class="mb-3">
                <label>Billing Address</label>
                <textarea class="form-control" id="billingAddress" name="billingAddress" rows="2"
                          onchange="validateBilling(); validateForm()"></textarea>
                <span id="billingError" class="text-danger"></span>
            </div>

            <!-- Shipping Address -->
            <div class="mb-3">
                <label>Shipping Address same as Billing?</label><br>
                <input type="radio" name="sameAsBilling" value="yes" checked> Yes
                <input type="radio" name="sameAsBilling" value="no"> No
            </div>

            <div class="mb-3" id="shippingDiv" style="display:none;">
                <label>Shipping Address</label>
                <textarea class="form-control" id="shippingAddress" name="shippingAddress" rows="2"></textarea>
            </div>

            <!-- Payment Mode -->
            <div class="mb-3">
                <label>Payment Mode</label>
                <select class="form-select" name="paymentMode" onchange="validatePayment(); validateForm()">
                    <option value="">Select Payment Mode</option>
                    <option value="Online">Online</option>
                    <option value="Cash">Cash</option>
                    <option value="Cheque">Cheque</option>
                </select>
                <span id="paymentError" class="text-danger"></span>
            </div>

            <button type="submit" id="submitBtn" class="btn btn-outline-success w-100" disabled>Save Customer</button>
        </form>
        <!--  Added space before footer  -->
                <div style="height: 70px;"></div>
    </main>

    <jsp:include page="footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

    <script>
        const countryInput = document.getElementById('country');
        const stateSelect = document.getElementById('stateSelect');
        const citySelect = document.getElementById('citySelect');
        const submitBtn = document.getElementById('submitBtn');
        const shippingDiv = document.getElementById('shippingDiv');
        const shippingAddress = document.getElementById('shippingAddress');
        const billingAddress = document.getElementById('billingAddress');

        // Load states
        axios.get('/ManufacturerAndShowroomConnectivityPortal/api/states?country=' + encodeURIComponent(countryInput.value))
            .then(res => {
                stateSelect.innerHTML = '<option value="">Select State</option>';
                res.data.forEach(s => {
                    const opt = document.createElement('option');
                    opt.value = s;
                    opt.textContent = s;
                    stateSelect.appendChild(opt);
                });
            });

        // Load cities dynamically
        stateSelect.addEventListener('change', () => {
            const state = stateSelect.value;
            if (!state) return;
            axios.get('/ManufacturerAndShowroomConnectivityPortal/api/cities?country='
                + encodeURIComponent(countryInput.value)
                + '&state=' + encodeURIComponent(state))
                .then(res => {
                    citySelect.innerHTML = '<option value="">Select City</option>';
                    res.data.forEach(c => {
                        const opt = document.createElement('option');
                        opt.value = c;
                        opt.textContent = c;
                        citySelect.appendChild(opt);
                    });
                });
        });

        // Toggle shipping address
        document.querySelectorAll('input[name="sameAsBilling"]').forEach(radio => {
            radio.addEventListener('change', () => {
                if (radio.value === 'yes') {
                    shippingAddress.value = billingAddress.value;
                    shippingAddress.readOnly = true;
                    shippingDiv.style.display = 'block';
                } else {
                    shippingAddress.readOnly = false;
                    shippingAddress.value = '';
                    shippingDiv.style.display = 'block';
                }
            });
        });

        billingAddress.addEventListener('input', () => {
            const sameAsBilling = document.querySelector('input[name="sameAsBilling"][value="yes"]').checked;
            if (sameAsBilling) shippingAddress.value = billingAddress.value;
        });

        // =========================
        // Field Validations
        // =========================
        function validateName() {
            const name = document.getElementById("customerName").value;
            const err = document.getElementById("nameError");
            if (name.length < 3) { err.innerText = "Name must be at least 3 characters"; return false; }
            err.innerText = ""; return true;
        }

        function validateType() {
            const type = document.getElementById("customerType").value;
            const err = document.getElementById("typeError");
            if (!type) { err.innerText = "Select a customer type"; return false; }
            err.innerText = ""; return true;
        }

        async function validateEmail() {
            const email = document.getElementById("email").value;
            const err = document.getElementById("emailError");
            const name = document.getElementById("customerName").value;
            const type = document.getElementById("customerType").value;

            const regex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
            if (!regex.test(email)) {
                err.innerText = "Invalid email format";
                return false;
            }

            try {
                const res = await axios.get('/ManufacturerAndShowroomConnectivityPortal/checkDuplicate', {
                    params: { email, customerName: name, customerType: type }
                });

                if (res.data) {
                    err.innerText = "Email already exists";
                    return false;
                } else {
                    err.innerText = "";
                    return true;
                }
            } catch (e) {
                console.error(e);
                err.innerText = "Error checking email";
                return false;
            }
        }


        async function validatePhone() {
            const phone = document.getElementById("phoneNumber").value;
            const err = document.getElementById("phoneError");
            const name = document.getElementById("customerName").value;
            const type = document.getElementById("customerType").value;

            if (!/^\d{10}$/.test(phone)) {
                err.innerText = "Enter a valid 10-digit number";
                return false;
            }

            try {
                const res = await axios.get('/ManufacturerAndShowroomConnectivityPortal/checkDuplicate', {
                    params: { phone, customerName: name, customerType: type }
                });

                if (res.data) {
                    err.innerText = "Phone number already exists";
                    return false;
                } else {
                    err.innerText = "";
                    return true;
                }
            } catch (e) {
                console.error(e);
                err.innerText = "Error checking phone number";
                return false;
            }
        }


        async function validateGst() {
            const gst = document.getElementById("gstNumber").value;
            const err = document.getElementById("gstError");
            const name = document.getElementById("customerName").value;
            const type = document.getElementById("customerType").value;

            if (!/^[0-9A-Z]{15}$/.test(gst)) {
                err.innerText = "Invalid GST format";
                return false;
            }

            try {
                const res = await axios.get('/ManufacturerAndShowroomConnectivityPortal/checkDuplicate', {
                    params: { gst, customerName: name, customerType: type }
                });

                if (res.data) {
                    err.innerText = "GST already exists";
                    return false;
                } else {
                    err.innerText = "";
                    return true;
                }
            } catch (e) {
                console.error(e);
                err.innerText = "Error checking GST";
                return false;
            }
        }


        function validateState() {
            const state = stateSelect.value;
            const err = document.getElementById("stateError");
            if (!state) { err.innerText = "Select a state"; return false; }
            err.innerText = ""; return true;
        }

        function validateCity() {
            const city = citySelect.value;
            const err = document.getElementById("cityError");
            if (!city) { err.innerText = "Select a city"; return false; }
            err.innerText = ""; return true;
        }

        function validatePincode() {
            const pin = document.getElementById("pincode").value;
            const err = document.getElementById("pincodeError");
            if (!/^\d{6}$/.test(pin)) { err.innerText = "Enter valid 6-digit pincode"; return false; }
            err.innerText = ""; return true;
        }

        function validateBilling() {
            const bill = billingAddress.value;
            const err = document.getElementById("billingError");
            if (!bill) { err.innerText = "Billing required"; return false; }
            err.innerText = ""; return true;
        }

        function validatePayment() {
            const pay = document.querySelector('select[name="paymentMode"]').value;
            const err = document.getElementById("paymentError");
            if (!pay) { err.innerText = "Select payment mode"; return false; }
            err.innerText = ""; return true;
        }

        // =========================
        // Final form validation before submit
        // =========================
        async function validateForm() {
            const isValid =
                validateName() &&
                validateType() &&
                (await validateEmail()) &&
                (await validatePhone()) &&
                (await validateGst()) &&
                validateState() &&
                validateCity() &&
                validatePincode() &&
                validateBilling() &&
                validatePayment();

            submitBtn.disabled = !isValid;
        }

    </script>

</body>
</html>
