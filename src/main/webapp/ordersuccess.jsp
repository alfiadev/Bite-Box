<%@ page import="com.bitebox.model.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("loggedInUser");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Success | BiteBox</title>

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            margin: 0;
            padding: 0;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;

            /* Soft gradient background */
            background: linear-gradient(135deg, #fdfbfb 0%, #ebedee 100%);
        }

        .success-card {
            width: 450px;
            background: #ffffff;
            padding: 50px 35px;
            border-radius: 22px;
            text-align: center;

            /* Smooth shadow */
            box-shadow: 0 12px 35px rgba(0, 0, 0, 0.08);
            animation: fadeIn 0.8s ease;
        }

        /* CHECKMARK ANIMATION */
        .checkmark {
            width: 90px;
            height: 90px;
            margin: 0 auto 20px;
            border-radius: 50%;
            background: #10b981;
            display: flex;
            align-items: center;
            justify-content: center;
            animation: pop 0.5s ease;
        }

        .checkmark svg {
            width: 55px;
            height: 55px;
            stroke: white;
        }

        h1 {
            font-size: 34px;
            color: #111;
            margin: 10px 0 5px;
        }

        p {
            color: #555;
            font-size: 17px;
            margin-bottom: 25px;
        }

        .btn-home {
            display: inline-block;
            background: #ff4c00;
            color: white;
            padding: 12px 30px;
            border-radius: 10px;
            font-size: 16px;
            text-decoration: none;
            transition: 0.3s;
        }

        .btn-home:hover {
            background-color: #d93f00;
            transform: translateY(-2px);
            box-shadow: 0 4px 12px rgba(255, 80, 0, 0.3);
        }

        /* ANIMATIONS */
        @keyframes pop {
            0% { transform: scale(0.4); opacity: 0; }
            100% { transform: scale(1); opacity: 1; }
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(25px); }
            to   { opacity: 1; transform: translateY(0); }
        }

    </style>
</head>

<body>

<div class="success-card">

    <div class="checkmark">
        <svg fill="none" stroke-width="5" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round"
                d="M5 13l4 4L19 7"></path>
        </svg>
    </div>

    <h1>Order Confirmed!</h1>

    <p>
        Thank you <strong><%= (user != null) ? user.getName() : "Guest" %></strong>!  
        Your delicious meal is on the way 🍽️
    </p>

    <a href="<%= request.getContextPath() %>/restaurants" class="btn-home">
        Back to Home
    </a>

</div>

</body>
</html>
