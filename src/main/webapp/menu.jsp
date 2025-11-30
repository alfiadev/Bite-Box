<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.bitebox.model.Menu, com.bitebox.model.Restaurant" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu | BiteBox</title>

<!-- Google Fonts -->
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&family=Pacifico&display=swap" rel="stylesheet">

<style>
/* ====== GLOBAL STYLES ====== */
/* ===== HEADER STYLING ===== */
header {
  background-color: #e53935;
  color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 50px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

header h1 {
  font-family: 'Pacifico', cursive;
  font-size: 38px;
  margin: 0;
  color: #fff;
  text-shadow: 2px 2px 5px rgba(0,0,0,0.3);
}

/* ===== HOME BUTTON ===== */
.home-btn {
  text-decoration: none;
  background-color: white;
  color: #e53935;
  padding: 10px 18px;
  border-radius: 25px;
  font-weight: 600;
  font-size: 16px;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: 8px;
  box-shadow: 0 3px 8px rgba(255, 255, 255, 0.3);
}

.home-btn:hover {
  background-color: #fff4f4;
  transform: translateY(-2px);
  box-shadow: 0 4px 10px rgba(0,0,0,0.2);
}

/* Optional: Smaller screen responsive fix */
@media (max-width: 600px) {
  header {
    flex-direction: column;
    gap: 10px;
  }

  .home-btn {
    font-size: 14px;
    padding: 8px 14px;
  }
}

/* Restaurant header container */
.restaurant-banner {
  position: relative;
  width: 100%;
  height: 300px;
  overflow: hidden;
  border-radius: 12px;
  margin-bottom: 20px;
}

/* Cover image */
.restaurant-banner img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  filter: brightness(60%);
  transition: transform 0.4s ease;
}

.restaurant-banner:hover img {
  transform: scale(1.03);
}

/* Dark overlay with gradient for text readability */
.banner-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(to top, rgba(0, 0, 0, 0.7), rgba(0, 0, 0, 0.2));
  display: flex;
  align-items: flex-end;
  padding: 30px;
  color: white;
}

/* Text styles inside overlay */
.restaurant-details h1 {
  font-size: 32px;
  margin: 0 0 8px;
  font-weight: 700;
}

.restaurant-details .cuisine {
  font-size: 16px;
  color: #f1f1f1;
  margin: 0;
}

.restaurant-details .rating {
  font-size: 16px;
  margin-top: 5px;
  font-weight: 500;
}

.restaurant-details .address {
  margin-top: 6px;
  font-size: 14px;
  color: #ddd;
}
.menu-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
  width: 70%;
  margin: 0 auto;
}

.menu-row {
  display: flex;
  align-items: flex-start;
  background: #fff;
  padding: 15px;
  border-radius: 10px;
  box-shadow: 0 2px 6px rgba(0,0,0,0.1);
  gap: 15px;
}

.menu-thumb {
  width: 80px;
  height: 80px;
  border-radius: 8px;
  object-fit: cover;
  flex-shrink: 0;
}

.menu-info {
  flex: 1;
}

.menu-info h3 {
  margin: 0;
  font-size: 18px;
  color: #e53935;
}

.menu-info .desc {
  color: #555;
  font-size: 14px;
  margin: 5px 0;
}

.menu-info .price {
  color: #111;
  font-weight: bold;
  margin: 4px 0;
}

.menu-info .rating {
  color: #f39c12;
  font-size: 14px;
}

.add-form {
  margin-top: 6px;
}

.qty {
  width: 45px;
  text-align: center;
  border: 1px solid #ccc;
  border-radius: 4px;
  margin-right: 8px;
  padding: 3px;
}

.add-btn {
  background: #4CAF50;
  color: white;
  border: none;
  padding: 6px 12px;
  border-radius: 6px;
  cursor: pointer;
}

.add-btn:hover {
  background: #45a049;
}

.unavailable {
  color: red;
  font-weight: bold;
}

</style>
</head>
<body>

<!-- ====== HEADER ====== -->
<header>
  <h1>BiteBox 🍴</h1>
  <a href="<%= request.getContextPath() %>/restaurants" class="home-btn"> Home</a>

</header>

<!-- ====== RESTAURANT DETAILS ====== -->
<div class="restaurant-info">
<%
Restaurant restaurant = (Restaurant) request.getAttribute("restaurant");
if (restaurant != null) {
%>
<div class="restaurant-banner">
    <img src="<%= restaurant.getImagePath() %>" alt="<%= restaurant.getName() %>">
    <div class="banner-overlay">
        <div class="restaurant-details">
            <h1><%= restaurant.getName() %></h1>
            <p class="cuisine"><%= restaurant.getCuisineType() %></p>
            <p class="rating">⭐ <%= restaurant.getRating() %></p>
            <p class="address"><%= restaurant.getAddress() %></p>
        </div>
    </div>
</div>
<%
} else {
%>
<h2>Restaurant not found</h2>
<%
}
%>
</div>

<!-- ====== MENU LIST ====== -->
<div class="menu-section">
  <h3 class="menu-title">Menu Items</h3>
  <div class="menu-list">
  <%
    List<Menu> menuList = (List<Menu>) request.getAttribute("menuList");
    if (menuList != null && !menuList.isEmpty()) {
      for (Menu m : menuList) {
  %>
    <div class="menu-row">
      <img src="<%= m.getImagePath() %>" alt="<%= m.getName() %>" class="menu-thumb">

      <div class="menu-info">
        <h3><%= m.getName() %></h3>
        <p class="desc"><%= m.getDescription() %></p>
        <p class="price">₹<%= m.getPrice() %></p>
        <p class="rating">⭐ <%= m.getRatings() %></p>
        
        <% if (m.isAvailable()) { %>
          <form action="AddToCartServlet" method="post" class="add-form">
            <input type="hidden" name="menuId" value="<%= m.getMenuId() %>">
            <input type="hidden" name="name" value="<%= m.getName() %>">
            <input type="hidden" name="price" value="<%= m.getPrice() %>">
            <input type="hidden" name="imagePath" value="<%= m.getImagePath() %>">
            <input type="hidden" name="restaurantId" value="<%= m.getRestaurantId() %>">
            <input type="number" name="quantity" value="1" min="1" class="qty">
            <button type="submit" class="add-btn">Add to Cart 🛒</button>
          </form>
        <% } else { %>
          <p class="unavailable">Currently Unavailable ❌</p>
        <% } %>
      </div>
    </div>
  <%
      }
    } else {
  %>
    <p style="text-align:center; color:#777;">No menu items available for this restaurant.</p>
  <%
    }
  %>
  </div>
</div>


<!-- ====== FOOTER ====== -->
<footer>
  © 2025 BiteBox | All rights reserved.
</footer>

</body>
</html>