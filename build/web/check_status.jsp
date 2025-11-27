<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>PharmaCheck - Check Medicine Status</title>
    <link rel="stylesheet" href="style.css">
    <style>
    body {
        background: linear-gradient(120deg, #ecf4fa 0%, #f9fbe6 100%);
        font-family: 'Segoe UI', Arial, sans-serif;
        color: #223045;
        min-height: 100vh;
        margin: 0;
         background:url('dashboard_bg.jpg') no-repeat center center fixed;
         background-size: cover;
    }
    .center-form {
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        min-height: 70vh;
        text-align: center;
    }
    input[type="text"] {
        padding:12px; width:280px; border-radius:6px; border:1px solid #adc9e7;
        font-size:1.1rem; margin-bottom:22px;
    }
    .form-btn {
        background: #e9f2fd;
        color: #2460be;
        font-size: 1.18rem;
        font-weight: 600;
        border-radius: 8px;
        border: none;
        padding: 12px 40px;
        box-shadow: 0 2px 10px #dbeafe;
        transition:.2s;
        cursor:pointer;
    }
    .form-btn:hover { background: #dbeafe; color: #16998a;}
    </style>
</head>
<body>
<div style="text-align:center; margin-top:48px;">
    <span style="color:#2460be; font-size:2.3rem; font-weight:bold;">PharmaCheck</span>
</div>
<div class="center-form">
    <h2 style="color:#2460be;">Check Medicine Status</h2>
    <form action="CheckStatusServlet" method="post">
        <input type="text" name="medicineId" placeholder="Enter Medicine / QR ID" required>
        <button type="submit" class="form-btn">Check Status</button>
    </form>
</div>
</body>
</html>
