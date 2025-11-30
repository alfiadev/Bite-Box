<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ page import="java.util.List" %> 
    <%@page import="com.bitebox.model.Menu" %>
<!DOCTYPE html>
<html>
<head>
<style>
.search-box {
    display: flex;
    align-items: center;
}

/* ---------- CARD GRID ---------- */
.results-container {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 20px;
    padding: 20px;
}

.item-card {
    background: #ffffff;
    padding: 15px;
    border-radius: 10px;
    box-shadow: 0 2px 6px rgba(0,0,0,0.1);
    text-align: center;
    transition: 0.3s ease;
}

.item-card:hover {
    transform: translateY(-4px);
    box-shadow: 0 4px 12px rgba(0,0,0,0.15);
}

.item-card img {
    width: 140px;
    height: 120px;
    object-fit: cover;
    border-radius: 8px;
    margin-bottom: 10px;
}

.item-card h3 {
    margin: 8px 0;
    font-size: 18px;
}

.item-card p {
    margin: 4px 0;
    color: #444;
    font-size: 14px;
}
</style>

<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Search results for: <%= request.getAttribute("keyword") %></h2>

<%
    List<Menu> results = (List<Menu>) request.getAttribute("results");
    if (results == null || results.isEmpty()) {
%>
        <p>No results found.</p>

<%
    } else {
%>

<div class="results-container">
<%
        for (Menu m : results) {
%>
    <div class="item-card">
        <img src="<%= m.getImagePath() %>" alt="Food Image">

        <h3><%= m.getName() %></h3>
        <p><%= m.getDescription() %></p>
        <p><b>₹<%= m.getPrice() %></b></p>

        <a href="addToCart?menuId=<%= m.getMenuId() %>" 
           style="display:inline-block; padding:8px 14px; 
                  background:#e53935; color:white; border-radius:8px;
                  text-decoration:none; font-weight:bold;">
            Add to Cart
        </a>
    </div>
<%
        }
%>
</div>

<%
    }
%>

</body>
</html>