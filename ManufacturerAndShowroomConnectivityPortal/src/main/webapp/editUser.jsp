<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>

<jsp:include page="/header.jsp" />

<!-- Google Font + Font Awesome -->
<link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

<style>
    /* ======================= BACKGROUND ======================= */
    .page-background {
        background: url('${pageContext.request.contextPath}/images/user-edit.jpg')
        no-repeat center center fixed;
        background-size: cover;
        min-height: 100vh;
        padding-top: 10px !important;
        padding-bottom: 40px !important;
        font-family: 'Quicksand', sans-serif;
    }

    /* ======================= HEADING ======================= */
    .title-heading {
        text-align: center;
        font-size: 50px;
        font-weight: 900;
        margin-bottom: 10px;

        background: linear-gradient(90deg, #FF4B4B, #FF1A1A, #CC0000);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;

        -webkit-text-stroke: 1.3px #3d0066;
        text-shadow:
                0 0 10px rgba(166, 77, 255, 0.4),
                0 0 20px rgba(255, 0, 0, 0.35);
    }

    /* ======================= FORM CARD ======================= */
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

    /* ======================= PURPLE BUTTON ======================= */
    .btn-purple {
        background: linear-gradient(90deg, #8A2BE2, #A64DFF);
        color: white;
        font-weight: 600;
        border: none;
        transition: 0.25s;
    }
    .btn-purple:hover {
        background: linear-gradient(90deg, #7A1ED0, #8A2BE2);
        transform: translateY(-2px);
        box-shadow: 0px 4px 10px rgba(138, 43, 226, 0.35);
    }

</style>

<div class="page-background">
    <div class="container">

        <!-- Heading -->
        <h2 class="title-heading">
            <i class="fa-solid fa-user-pen"></i> Edit User
        </h2>

        <!-- ======================= FORM CARD ======================= -->
        <div class="form-card">

            <form action="updateUser" method="post" enctype="multipart/form-data">
                <input type="hidden" name="id" value="${user.id}">

                <div class="row g-3">

                    <div class="col-md-6">
                        <label class="form-label">First Name</label>
                        <input type="text" name="fristName" class="form-control"
                               value="${user.fristName}" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Last Name</label>
                        <input type="text" name="lastName" class="form-control"
                               value="${user.lastName}" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Email</label>
                        <input type="email" name="email" class="form-control"
                               value="${user.email}" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Phone Number</label>
                        <input type="text" name="phoneNumber" class="form-control"
                               value="${user.phoneNumber}" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Gender</label>
                        <select name="gender" class="form-select" required>
                            <option value="Male" <c:if test="${user.gender != null && user.gender.name() == 'Male'}">selected</c:if>>Male</option>
                            <option value="Female" <c:if test="${user.gender != null && user.gender.name() == 'Female'}">selected</c:if>>Female</option>
                        </select>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Role</label>
                        <select name="role" class="form-select" required>
                            <option value="Admin" <c:if test="${user.role != null && user.role.name() == 'Admin'}">selected</c:if>>Admin</option>
                            <option value="User" <c:if test="${user.role != null && user.role.name() == 'User'}">selected</c:if>>User</option>
                        </select>
                    </div>

                    <div class="col-md-12">
                        <label class="form-label">Password</label>
                        <input type="password" name="password" class="form-control"
                               value="${user.password}" required>
                    </div>

                    <!-- Buttons -->
                    <div class="col-12 text-center mt-3 mb-2">
                        <button type="submit" class="btn btn-purple px-4">
                            <i class="fa-solid fa-save"></i> Update User
                        </button>

                        <a href="viewUsers" class="btn btn-secondary ms-2">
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
