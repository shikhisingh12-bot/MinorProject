<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register Medicine</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<h2>Register Medicine / Consumable</h2>
<form action="registerMedicine" method="post">
    Medicine / QR ID: <input type="text" name="medicineId" required><br>
    Name: <input type="text" name="name" required><br>
    Manufacturer: <input type="text" name="manufacturer"><br>
    Batch No: <input type="text" name="batchNo"><br>
    Expiry Date (YYYY-MM-DD): <input type="text" name="expiryDate" required><br>
    <input type="submit" value="Save">
</form>
<p style="color:green;">
    <%= request.getAttribute("message") == null ? "" : request.getAttribute("message") %>
</p>
<a href="admin_dashboard.jsp">Back to Dashboard</a>
</body>
</html>
