<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Test Result</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Add Test Result</h2>
<form action="AddTestServlet" method="post">
    Medicine / QR ID: <input type="text" name="medicineId" required><br>
    Test Date (YYYY-MM-DD): <input type="text" name="testDate" required><br>
    Test Type: <input type="text" name="testType"><br>
    Result:
    <select name="result">
        <option value="PASS">Pass</option>
        <option value="FAIL">Fail</option>
        <option value="SUSPECT">Suspicious</option>
    </select><br>
    Score (0-100): <input type="number" name="score" min="0" max="100"><br>
    Remarks:<br>
    <textarea name="remarks" rows="3" cols="35"></textarea><br>
    <input type="submit" value="Save">
</form>
<p style="color:green;"><%= request.getAttribute("message") == null ? "" : request.getAttribute("message") %></p>
<a href="admin_dashboard.jsp">Back to Dashboard</a>
</body>
</html>
