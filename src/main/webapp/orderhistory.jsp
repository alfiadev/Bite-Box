<%@ page import="java.util.List" %>
<%@ page import="com.bitebox.model.OrderItem" %>

<%
    List<OrderItem> items = (List<OrderItem>) request.getAttribute("orderItems");
%>

<html>
<head>
<style>
.order-card {
    width: 90%;
    margin: 15px auto;
    padding: 15px;
    background: #fff;
    display: flex;
    gap: 20px;
    border-radius: 12px;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    align-items: center;
}
.order-card img {
    height: 90px;
    width: 90px;
    border-radius: 10px;
    object-fit: cover;
}
.order-info {
    flex: 1;
}
.item-name {
    font-size: 20px;
    font-weight: bold;
}
.item-price {
    color: #27ae60;
    font-weight: bold;
}
</style>
</head>

<body>

<h2 style="text-align:center; margin-bottom:20px;">Your Order History</h2>

<%
if (items != null && !items.isEmpty()) {
    for (OrderItem item : items) {
%>

<div class="order-card">
    <img src="<%= item.getImagePath() %>" alt="Food Image">

    <div class="order-info">
        <div class="item-name"><%= item.getName() %></div>
        <div>Quantity: <%= item.getQuantity() %></div>
        <div class="item-price">&#8377;<%= item.getItemPrice() %></div>
        <div>Total: &#8377;<%= item.getItemPrice() * item.getQuantity() %></div>
    </div>
</div>

<%
    }
} else {
%>

<h3 style="text-align:center;">No orders found.</h3>

<%
}
%>

</body>
</html>
