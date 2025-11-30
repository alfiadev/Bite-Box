<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import="java.util.* ,com.bitebox.model.Cart" %>
    
    <%
    List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
    double total = (double) request.getAttribute("total");
    String address = (String) request.getAttribute("address");
    String paymentMode = (String) request.getAttribute("paymentMode");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmation</title>
<style>

    body {
        font-family: 'Poppins', sans-serif;
        background: #f5f7fa;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 60%;
        margin: 40px auto;
    }

    .card {
        background: white;
        padding: 25px;
        border-radius: 16px;
        box-shadow: 0 4px 20px rgba(0,0,0,0.06);
        transition: 0.3s;
    }

    .card:hover {
        box-shadow: 0 6px 25px rgba(0,0,0,0.1);
    }

    h2 {
        text-align: center;
        font-size: 28px;
        color: #333;
        margin-bottom: 25px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
    }

    th {
        text-align: left;
        padding: 12px;
        font-size: 15px;
        background: #f0f2f5;
        color: #555;
    }

    td {
        padding: 12px;
        font-size: 14px;
        color: #333;
        border-bottom: 1px solid #eee;
    }

    tr:last-child td {
        border-bottom: none;
    }

    .total-box {
        margin-top: 25px;
        padding: 20px;
        background: #fafafa;
        border-radius: 12px;
        font-size: 20px;
        text-align: right;
        font-weight: 600;
        color: #222;
    }

    .confirm-btn {
        margin-top: 30px;
        width: 100%;
        padding: 14px;
        border: none;
        font-size: 16px;
        background: #3f8cff;
        color: white;
        border-radius: 10px;
        cursor: pointer;
        transition: 0.3s;
    }

    .confirm-btn:hover {
        background: #1f6af2;
    }

</style>

</head>
<body>

<h2>Order Confirmation</h2>

<div class="container">

<table>
    <tr>
        <th>Item</th>
        <th>Quantity</th>
        <th>Price (₹)</th>
        <th>Subtotal (₹)</th>
    </tr>

    <%
    List<Cart> cartItem = (List<Cart>) request.getAttribute("cartItem");
    if(cartItem != null && !cartItem.isEmpty()) {
        for(Cart item : cartItem) {
    %>
        <tr>
            <td><%= item.getName() %></td>
            <td><%= item.getQuantity() %></td>
            <td><%= item.getPrice() %></td>
            <td><%= item.getPrice() * item.getQuantity() %></td>
        </tr>
    <%
        }
    }
    %>
</table>

<div class="total-box">
    Total Amount: ₹<%= total %>
</div>

<form action="OrderSuccessServlet" method="post">
    <button type="submit" class="confirm-btn">Confirm Order</button>
</form>

</div>

</body>
</html>