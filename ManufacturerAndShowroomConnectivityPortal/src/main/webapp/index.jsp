

<!DOCTYPE html>

<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Laptop Shop | LapLink</title>

    <!-- ✅ Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- ✅ Custom Styles -->
    <style>
        body {
            font-family: 'Ubuntu', sans-serif;
            background-color: #f2f2f2;
            margin: 0;
            padding: 0;
        }

        #Background-img {
            background: url('images/index-background.png') no-repeat center center;
            background-size: cover;
            min-height: calc(100vh - 100px);
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .overlay-box {
            background: rgba(0, 0, 0, 0.5);
            padding: 40px;
            border-radius: 15px;
            text-align: center;
            color: white;
            box-shadow: 0 0 20px rgba(0, 0, 0, 0.4);
        }

        .overlay-box h1 {
            font-size: 2.5rem;
            font-weight: bold;
            color: #FFD700;
            text-shadow: 0 0 10px rgba(255, 215, 0, 0.8);
        }

        .overlay-box p {
            font-size: 1.1rem;
            margin: 15px 0;
        }

        .overlay-box .btn-shop {
            background: linear-gradient(90deg, #FFD700, #FFC700, #FFB700);
            color: black;
            font-weight: bold;
            border: none;
            border-radius: 25px;
            padding: 10px 25px;
            transition: 0.3s;
        }

        .overlay-box .btn-shop:hover {
            background: linear-gradient(90deg, #FFB700, #FFD700);
            transform: scale(1.05);
        }
    </style>

    <link rel="icon" type="image/x-icon" href="images/final project Icon.png">
</head>

<body>

    <!-- ✅ Header Include -->
    <jsp:include page="header.jsp">
        <jsp:param name="buttons" value="loginRegister" />
    </jsp:include>

    <!-- ✅ Hero / Background Section -->
    <div id="Background-img">
        <div class="overlay-box">
            <h1>Welcome to LapLink</h1>
            <p>Your trusted destination for premium laptops at unbeatable prices.</p>
            <a href="login" class="btn btn-shop">Get Started</a>
        </div>
    </div>

    <!-- ✅ Footer Include -->
    <jsp:include page="footer.jsp" />

    <!-- ✅ Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>
