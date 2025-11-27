<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Register New User</h2>
<form action="RegisterServlet" method="post">
    Name:<br>
    <input type="text" name="name" required><br>
    Email:<br>
    <input type="email" name="email" required><br>
    Password:<br>
    <input type="password" name="password" required><br>
    Role:<br>
    <select name="role" required>
        <option value="">--Select Role--</option>
        <option value="ADMIN">Admin</option>
        <option value="LAB">Lab/Inspector</option>
        <option value="USER">User/Pharmacist</option>
    </select><br><br>
    <input type="submit" value="Register">
</form>
<p style="color:green;"><%= request.getAttribute("message") == null ? "" : request.getAttribute("message") %></p>
<a href="login.jsp">Back to Login</a>
</body>
</html>
