<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.bitebox.model.Restaurant, com.bitebox.model.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome | BiteBox</title>

<!-- Google Fonts -->
<link href="https://fonts.googleapis.com/css2?family=Pacifico&family=Poppins:wght@400;600&display=swap" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Satisfy&display=swap" rel="stylesheet">

<style>

/* ---------------- GLOBAL ---------------- */
body {
  font-family: 'Poppins', sans-serif;
  background-color: #fff5f5;
  margin: 0;
  padding: 0;
}

/* =============== HEADER GRID (FINAL) =============== */
/* LEFT = logo | CENTER = search + welcome | RIGHT = buttons */
.header-grid {
  background-color: #e53935;
  color: white;
  display: grid;
  grid-template-columns: 1fr 2fr 1fr; /* left | center | right */
  align-items: center;
  padding: 14px 40px;
  gap: 16px;
}

/* LEFT */
.header-left .logo h1 {
  font-family: 'Pacifico', cursive;
  font-size: 36px;
  margin: 0;
  color: #fff;
}

/* CENTER (search + welcome text) */
.header-center {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.search-box {
  width: 100%;
  max-width: 520px;
  background: white;
  border-radius: 24px;
  display: flex;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0,0,0,0.12);
}

.search-box input {
  flex: 1;
  border: none;
  padding: 10px 16px;
  outline: none;
  font-size: 16px;
}

.search-box button {
  border: none;
  background: white;
  padding: 10px 16px;
  cursor: pointer;
  font-size: 18px;
}

.header-welcome {
  margin-top: 8px;
  font-size: 18px;
  font-weight: 600;
}

/* RIGHT BUTTONS */
.header-right {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
.auth-buttons {
  display: flex;
  align-items: center;
  gap: 12px;
}


.auth-buttons a {
  color: #e53935;
  background: white;
  padding: 8px 14px;
  border-radius: 8px;
  text-decoration: none;
  font-weight: bold;
}

.auth-buttons a:hover {
  background: #fbe9e7;
}

.auth-buttons form button {
  color: #e53935;
  background: white;
  padding: 8px 14px;
  border-radius: 8px;
  font-weight: bold;
  border: none;
  cursor: pointer;
}

.auth-buttons form button:hover {
  background: #fbe9e7;
}

/* ---------------- RESTAURANTS ---------------- */
.section-title {
  text-align: center;
  margin-top: 40px;
  font-size: 36px;
  font-family: 'Satisfy', cursive;
  color: #e53935;
  text-decoration: underline;
}

.restaurant-container {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  padding: 30px;
}

.restaurant-card {
  background-color: white;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  padding: 15px;
  text-align: center;
  transition: 0.2s;
}

.restaurant-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.2);
}

.restaurant-card img {
  width: 100%;
  height: 160px;
  object-fit: cover;
  border-radius: 8px;
}

footer {
  text-align: center;
  background-color: #e53935;
  padding: 10px;
  color: white;
  margin-top: 40px;
}

</style>
</head>


<body>

<!-- =============== HEADER (FINAL LAYOUT) =============== -->
<header class="header-grid">

  <!-- LEFT LOGO -->
  <div class="header-left">
    <div class="logo">
      <h1>BiteBox 🍴</h1>
    </div>
  </div>

  <!-- CENTER : Search + Welcome -->
  <div class="header-center">

    <form action="SearchServlet" method="get" class="search-box">
      <input type="text" name="keyword" placeholder="Search food or restaurant..." required>
      <button type="submit">🔍</button>
    </form>

    <div class="header-welcome">
      <%
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
      %>
          Welcome <b><%= loggedInUser.getName() %></b>
      <%
        } else {
      %>
          Welcome Guest
      <%
        }
      %>
    </div>

  </div>

  <!-- RIGHT BUTTONS -->
  <div class="header-right">
    <div class="auth-buttons">
      <%
        if (loggedInUser == null) {
      %>
          <a href="login.jsp">Login</a>
          <a href="signup.jsp">Sign Up</a>
          <a href="cart.jsp">🛒 Cart</a>
      <%
        } else {
      %>
          <div class="auth-buttons" style="display:flex; align-items:center; gap:12px;">
    <a href="OrderHistoryServlet">📜 Order History</a>
    <a href="cart">🛒 Cart</a>

    <form action="${pageContext.request.contextPath}/logout" method="post" 
          style="display:inline-flex; margin:0; padding:0;">
        <button type="submit"
                style="color:#e53935; background:white; padding:8px 14px; 
                       border-radius:8px; font-weight:bold; border:none; cursor:pointer;">
            🚪 Logout
        </button>
    </form>
</div>


      <%
        }
      %>
    </div>
  </div>

</header>



<!-- =============== RESTAURANTS =============== -->
<h2 class="section-title">Top Restaurants Near You</h2>

<div class="restaurant-container">
<%
  List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
  if (restaurants != null && !restaurants.isEmpty()) {
    for (Restaurant r : restaurants) {
%>

  <div class="restaurant-card">
    <img src="<%= r.getImagePath() != null ? r.getImagePath() : "default-restaurant.jpg" %>" alt="<%= r.getName() %>">
    <h3><%= r.getName() %></h3>
    <p><%= r.getCuisineType() %></p>
    <p>Rating: <%= r.getRating() %></p>
    <a href="menu?restaurantId=<%= r.getRestaurantId() %>">View Menu</a>
  </div>

<%
    }
  } else {
%>
    <p style="text-align:center; grid-column:1 / -1;">No restaurants available.</p>
<%
  }
%>
</div>


<footer>
  © 2025 BiteBox | All rights reserved.
</footer>

</body>
</html>
