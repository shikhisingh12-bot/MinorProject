<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>PharmaCheck - Medicine Status Result</title>
    <link rel="stylesheet" href="style.css">
    <style>
    body {
        background: linear-gradient(120deg, #ecf4fa 0%, #f9fbe6 100%);
        font-family: 'Segoe UI', Arial, sans-serif;
        color: #223045;
        margin: 0; min-height: 100vh;
        background:url('dashboard_bg.jpg') no-repeat center center fixed;
    background-size: cover;
    
    }
    .center-dialog {
        display: flex; flex-direction: column; align-items: center; justify-content: center; min-height: 60vh; text-align: center;
    }
    .alert-box {
        display: inline-block;
        padding: 38px 44px;
        border-radius: 18px;
        box-shadow: 0 4px 32px #dbe4f5;
        font-size: 2rem;
        font-weight: 600;
        margin-top: 42px;
        margin-bottom: 24px;
        background: #fff;
    }
    .alert-icon {
        font-size: 4rem;
        vertical-align: middle;
        display: block;
        margin-bottom: 16px; line-height: 1;
    }
    .status-authentic { color: #169939; border:2px solid #169939; }
    .status-expired { color: #d7534c; border:2px solid #d7534c;}
    .status-failed { color: #ea7d00; border:2px solid #ea7d00;}
    .alert-text { display:block; margin-top:8px; font-size: 2rem; }
    .alert-action {
        background: #e9f2fd;
        color: #2460be;
        text-decoration: none;
        font-size: 1.1rem;
        padding: 12px 36px;
        border-radius: 10px;
        margin-top: 10px;
        box-shadow:0 2px 12px #dbe4f5;
        font-weight: bold;
        transition:.2s;
        border:none;
        display:inline-block;
    }
    .alert-action:hover { background:#dbeafe; color:#16998a; }
    input[type="text"] {
        padding:10px; width:80%; border-radius:6px; border:1px solid #adc9e7; font-size:1.1rem; margin-bottom:18px;
    }
    </style>
</head>
<body>
<div style="text-align:center; margin-top:36px;">
    <span style="color:#2460be; font-size:2.1rem; font-weight:bold; font-family:'Segoe UI',Arial,sans-serif;">PharmaCheck</span>
</div>
<%
  String statusMsg = (String) request.getAttribute("statusMsg");
  String statusClass = "status-authentic";
  String icon = "&#x2705;";
  if (statusMsg != null) {
    if (statusMsg.toLowerCase().contains("expired")) {
      statusClass = "status-expired";
      icon = "&#x26A0;";
    } else if (statusMsg.toLowerCase().contains("fail") || statusMsg.toLowerCase().contains("suspect")
            || statusMsg.toLowerCase().contains("please enter")
            || statusMsg.toLowerCase().contains("medicine not registered")
            || statusMsg.toLowerCase().contains("not tested yet")) {
      statusClass = "status-failed";
      icon = "&#x274C;";
    }
%>
<div class="center-dialog">
  <div class="alert-box <%= statusClass %>">
    <span class="alert-icon"><%= icon %></span>
    <span class="alert-text"><%= statusMsg %></span>
  </div>
  <form action="CheckStatusServlet" method="post" style="margin-top:18px;">
    <input type="text" name="medicineId" placeholder="Check another Medicine / QR ID" required>
    <button type="submit" class="alert-action">Check Again</button>
  </form>
  <a href="admin_dashboard.jsp" class="alert-action" style="margin-top:10px; background:#eceefe;">Back to Dashboard</a>
</div>
<% } %>
</body>
</html>
