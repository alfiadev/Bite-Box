<%@ page import="java.util.*, com.bitebox.model.Cart" %>
<%@ page import="java.util.List" %>

<%@ page import="com.bitebox.model.User" %>
<%@ page import="javax.servlet.http.HttpSession" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page contentType="text/html;charset=UTF-8" %>

<%
   // HttpSession session= request.getSession(false);
    User user = (session != null) ? (User) session.getAttribute("loggedInUser") : null;
    List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title> Cart | BiteBox</title>
  <style>
   body {
            font-family: 'Poppins', sans-serif;
            margin: 0;
            background-color: #f8fafc;
            color: #333;
        }

        header {
            background: #ff4c00;
            color: white;
            text-align: center;
            padding: 15px;
            font-size: 26px;
            letter-spacing: 1px;
        }

        .cart-container {
            width: 85%;
            max-width: 1000px;
            margin: 30px auto;
            background: white;
            border-radius: 15px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            padding: 20px 30px;
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 25px;
        }

        .cart-item {
            display: flex;
            align-items: center;
            justify-content: space-between;
            border-bottom: 1px solid #e2e8f0;
            padding: 15px 0;
        }

        .cart-item img {
            width: 90px;
            height: 90px;
            border-radius: 10px;
            object-fit: cover;
        }

        .item-details {
            flex: 1;
            margin-left: 20px;
        }

        .item-details h4 {
            margin: 0;
            color: #222;
        }

        .item-details p {
            margin: 5px 0;
            color: #555;
            font-size: 14px;
        }

        .item-actions form {
            display: inline-block;
            margin: 0 5px;
        }

        input[type="number"] {
            width: 55px;
            padding: 5px;
            border: 1px solid #ccc;
            border-radius: 6px;
            text-align: center;
        }

        .btn {
            border: none;
            padding: 8px 12px;
            border-radius: 6px;
            cursor: pointer;
            font-weight: 600;
            transition: 0.3s;
        }

        .btn.update {
            background-color: #3b82f6;
            color: white;
        }

        .btn.update:hover {
            background-color: #2563eb;
        }

        .btn.delete {
            background-color: #ef4444;
            color: white;
        }

        .btn.delete:hover {
            background-color: #dc2626;
        }

        .btn.addmore {
            background-color: #10b981;
            color: white;
            font-size: 16px;
            margin-top: 20px;
        }

        .btn.addmore:hover {
            background-color: #059669;
        }

        .total {
            text-align: right;
            font-size: 18px;
            font-weight: 600;
            margin-top: 20px;
            color: #222;
        }

        .actions {
            display: flex;
            justify-content: space-between;
            margin-top: 30px;
        }

        .empty {
            text-align: center;
            color: #666;
            font-size: 18px;
            padding: 50px 0;
        }
  </style>
</head>
<body>
  <div class="cart-container">
   <h2>Hello, <%= (user != null) ? user.getName() : "Guest" %>!</h2>

    <%
    //  List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
    
      if (cartItems == null || cartItems.isEmpty()) {
    %>
      
       <div class="empty">
            <p>Your cart is empty!</p>
            <a href="<%= request.getContextPath() %>/restaurants">
                <button class="btn addmore">Add Items</button>
            </a>
        </div>
      
    <%
      } else {
          double totalPrice = 0;
          for (Cart c : cartItems) {
              double subtotal = c.getPrice() * c.getQuantity();
              totalPrice += subtotal;
    %>

      <div class="cart-item">
        <img src="<%= c.getImagePath() %>" alt="<%= c.getName() %>">
        <div class="cart-details">
          <h3><%= c.getName() %></h3>
          <p>Price: ₹<%= c.getPrice() %></p>
          <p>Quantity: <%= c.getQuantity() %></p>
        </div>

        <div class="actions">
          <!-- Update Quantity -->
          <form action="AddToCartServlet" method="post" style="display:inline;">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="cartId" value="<%= c.getCartId() %>">
           
            <input type="number" name="quantity" min="1" value="<%= c.getQuantity() %>" style="width:60px; padding:5px;">
             
             <button type="submit" class="btn update">Update</button>
          </form>
        
        
        
          <!-- Delete Item -->
          <form action="AddToCartServlet" method="post" style="display:inline;">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="cartId" value="<%= c.getCartId() %>">
            <button type="submit" class="btn delete">Remove</button>
          </form>
        </div>
      </div>

    <%
          } // for loop
    %>
        <div class="total">Total: ₹<%= String.format("%.2f", totalPrice) %></div>

        <div class="actions">
<a href="<%= request.getContextPath() %>/menu?restaurantId=<%= session.getAttribute("restaurantId") %>">
    <button type="button" class="btn addmore">Add More Items</button>
</a>
      
             <!-- Payment Mode & Checkout -->
             
            <form action="CheckoutServlet" method="get">
    <button type="submit" class="btn update">Proceed to Checkout</button>
</form>

        </div>
    <%
        } // end else
    %>
  </div>
</body>
</html>
