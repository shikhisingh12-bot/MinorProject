<%@ page import="java.sql.*" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Medicines</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>All Medicines (JSP Direct DB Access)</h2>
<table border="1" cellpadding="6" style="background:#fff;width:90%;margin:auto;">
    <tr style="background:#eceefe;">
        <th>Medicine ID</th>
        <th>Name</th>
        <th>Manufacturer</th>
        <th>Batch</th>
        <th>Expiry Date</th>
        <th>Status</th>
    </tr>
<%
    Connection con = null;
    Statement st = null;
    ResultSet rs = null;
    try {
        Class.forName("com.mysql.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql:///mqm_db?useSSL=false", "root", "root");
        st = con.createStatement();
        rs = st.executeQuery("SELECT medicine_id, name, manufacturer, batch_no, expiry_date FROM medicines");
        java.sql.Date today = new java.sql.Date(System.currentTimeMillis());
        while(rs.next()) {
            String status = "";
            java.sql.Date expiry = rs.getDate("expiry_date");
            if (expiry.before(today)) status = "Expired";
            else status = "Active";
%>
    <tr>
        <td><%= rs.getString("medicine_id") %></td>
        <td><%= rs.getString("name") %></td>
        <td><%= rs.getString("manufacturer") %></td>
        <td><%= rs.getString("batch_no") %></td>
        <td><%= expiry %></td>
        <td><b><%= status %></b></td>
    </tr>
<%
        }
    } catch(Exception e) {
%>
    <tr>
        <td colspan="6" style="color:red;"><%= e %></td>
    </tr>
<%
    } finally {
        try { if (rs != null) rs.close(); } catch(Exception e) {}
        try { if (st != null) st.close(); } catch(Exception e) {}
        try { if (con != null) con.close(); } catch(Exception e) {}
    }
%>
</table>
<br>
<div style="text-align:center;">
    <a href="admin_dashboard.jsp">Back to Dashboard</a>
</div>
</body>
</html>
