<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Login - LAPLINK</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body { font-family: 'Ubuntu', sans-serif; background-color: #f2f2f2; }
    .login-container {
      max-width: 400px; margin: 80px auto; padding: 25px;
      background: white; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
    #Background-img {
              background: no-repeat center center;
              background-size: cover;
              min-height: calc(100vh - 100px);
              display: flex;
              align-items: center;
              justify-content: center;
            }
  </style>
        <link rel="icon" type="images/x-icon" href="images/projlogo.jpg">
</head>
<body>

  <jsp:include page="header.jsp">
    <jsp:param name="buttons" value="home"/>
  </jsp:include>

   <!-- Background Section -->
        <div id="Background-img" style="background-image: url('images/home-background.jpeg');">
          <div class="col-12 col-md-8 col-lg-6 text-center">
           <div class="login-container text-center">
               <h3 class="mb-4">Login to LAPLINK</h3>

               <form action="loginUser" method="post">
                 <div class="mb-3">
                   <input type="text" name="emailOrPhone" class="form-control" placeholder="Email or Phone" required>
                 </div>
                 <div class="mb-3">
                   <input type="password" name="password" class="form-control" placeholder="Password" required>
                 </div>
                 <button type="submit" class="btn btn-primary w-100">Login</button>
                 <div class="text-center mt-3">
                             <small>Can’t remember your password? <br><a href="forgotPassword">Forgot Password?</a></small>
                 </div>
               </form>

               <c:if test="${not empty error}">
                 <div class="alert alert-danger mt-3">${error}</div>
               </c:if>
             </div>
          </div>
        </div>

  <!-- ✅ Footer Include -->
    <jsp:include page="footer.jsp" />
</body>
</html>
