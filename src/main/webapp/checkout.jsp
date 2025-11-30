<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout | BiteBox</title>
<style>
    body {
        font-family: 'Poppins', sans-serif;
        background-color: #f8fafc;
        margin: 0;
        padding: 0;
    }
    .checkout-container {
        width: 400px;
        margin: 80px auto;
        background: white;
        padding: 30px;
        border-radius: 15px;
        box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    }
    h2 {
        text-align: center;
        color: #333;
    }
    label {
        font-weight: 600;
        display: block;
        margin-top: 15px;
    }
    input, select {
        width: 100%;
        padding: 10px;
        border: 1px solid #ccc;
        border-radius: 6px;
        margin-top: 5px;
        font-size: 14px;
    }
    .btn {
        background-color: #ff4c00;
        color: white;
        border: none;
        padding: 10px 15px;
        border-radius: 8px;
        font-size: 16px;
        margin-top: 20px;
        width: 100%;
        cursor: pointer;
    }
    .btn:hover {
        background-color: #e03e00;
    }
</style>
</head>
<body>
    <div class="checkout-container">
        <h2>Checkout</h2>
        <form action="CheckoutServlet" method="post">
            <label>Delivery Address</label>
            <input type="text" name="address" required placeholder="Enter your delivery address">

            <label>Payment Mode</label>
            <select name="modeOfPayment" required>
    <option value="">Select Payment Method</option>

    <option value="CASH">Cash on Delivery</option>
    <option value="CREDIT_CARD">Credit Card</option>
    <option value="UPI">UPI</option>
    <option value="WALLET">Wallet</option>
</select>

            <button type="submit" class="btn">Confirm Order</button>
        </form>
    </div>
</body>
</html>
