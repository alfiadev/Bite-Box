<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sign Up</title>
<style>
body {
  font-family: 'Poppins', sans-serif;
  background-image: url('background.png'); 
  background-size: cover;        
  background-position: center;   
  background-repeat: no-repeat; 
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  margin: 0;
}
form {
  background-color: #ddc7c7;
  padding: 25px 40px;
  border-radius: 15px;
  box-shadow: 0 4px 10px rgba(0,0,0,0.2);
  width: 474px;
  text-align: center;
}
h2 {
  text-align: center;
  color: #333;
}
input[type=text], input[type=password], input[type=email] {
  width: 80%;
  padding: 10px;
  margin: 10px 0;
  border-radius: 8px;
  border: 1px solid #ccc;
}
input[type=submit] {
  width: 40%;
  padding: 8px;
  background-color: #e53935;
  border: none;
  color: white;
  font-size: 16px;
  border-radius: 8px;
  cursor: pointer;
  display: inline-block;
}
input[type=submit]:hover {
  background-color: #cd1515;
}
p {
  text-align: center;
  margin-top: 10px;
}
a {
  text-decoration: none;
  color: #c32210;
  font-weight: bold;
}
a:hover {
  text-decoration: underline;
}
</style>
</head>
<body>
<div>

<form action="signup" method="post">
<div class="signup-container">
  <h2>Sign Up</h2>
<img alt="logo" src="logo.png" width="80" height="80" style="border-radius: 50%;">
</div>
  <input type="text" name="name" placeholder=" Name" required>
  <input type="email" name="email" placeholder="Email" required>
  <input type="text" name="userName" placeholder="uername" required>
  <input type="password" name="password" placeholder="Password" required>
  <input type="submit" value="Sign Up">
  <p>Already have an account? <a href="login.jsp">Login</a></p>
</form>

<% 
String error = (String) request.getAttribute("errorMessage");


if(error!=null){

%>
<p style="color:red;"><%= error %></p>
<% } %>
</div>

</body>
</html>