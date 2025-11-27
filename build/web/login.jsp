<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Login</h2>
<form action="LoginServlet" method="post">
    Email:<br>
    <input type="text" name="email" required><br>
    Password:<br>
    <input type="password" name="password" required><br>
    <input type="submit" value="Login">
</form>
<p style="color:red;"><%= request.getAttribute("message") == null ? "" : request.getAttribute("message") %></p>
</body>
</html>
