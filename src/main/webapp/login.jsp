<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<style>
body {
  font-family: 'Poppins', sans-serif;
  background-image: url('bitebox.png'); 
   display: flex;
  justify-content: flex-start; /* push form to left */
  align-items: center;         /* vertically center */
  height: 100vh;
  margin: 0;
  padding-left: 100px; 
}
form {
   background-color: #fbd7d7;
  padding: 111px 58px;
  border-radius: 15px;
  box-shadow: 0 4px 10px rgba(0,0,0,0.2);
  width: 320px;
}
h2 {
  text-align: center;
  color: #333;
}
input[type=text], input[type=password] {
  width: 90%;
  padding: 19px;
  margin: 9px -5px;
  border-radius: 20px;
  border: 2px solid #ccc;
}
input[type=submit] {
  width: 50%;
  padding: 10px;
  background-color: #e53935;
  border: none;
  color: white;
  font-size: 18px;
  border-radius: 8px;
  cursor: pointer;
  display: block;           /* makes centering possible */
  margin: 20px auto 0 auto;
}
input[type=submit]:hover {
  background-color:#cd1515;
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

<div class= "login-container">

<h2>Login</h2>
<%= request.getAttribute("error") != null? request.getAttribute("error"):"" %>
 <!-- Show error message if login fails -->

<p class="error">



</p>

<form action="login" method="post">
 <label>Email:</label><br>
 
  <input type="text" name="email" required><br><br>
  
  <label>Password:</label><br>
  
  <input type="password" name="password"required><br><br>
  
  <input type="submit" value="Login">
  

 
  <p>Don’t have an account? <a href="signup.jsp">Sign Up</a></p>
</form>


</div>

</body>
</html>