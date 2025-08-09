<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.models.Order" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>USFOODS - Orders</title>
  <style>
    body {
      margin: 0;
      font-family: 'Georgia', serif;
      min-height: 100vh;
      background: linear-gradient(135deg, #2d0b4e 0%, #4b2067 60%, #ffb86b 100%);
    }
    .navbar {
      background: rgba(44, 16, 72, 0.96);
      color: #fff;
      padding: 0 40px;
      height: 64px;
      display: flex;
      align-items: center;
      justify-content: space-between;
      font-family: 'Georgia', serif;
      box-shadow: 0 2px 16px rgba(80, 60, 120, 0.18);
    }
    .navbar-left {
      font-size: 1.7rem;
      font-weight: bold;
      letter-spacing: 2px;
      color: #fff;
      text-transform: uppercase;
      background: linear-gradient(90deg, #a259e6 0%, #6c38a2 100%);
      padding: 8px 24px;
      border-radius: 0 0 18px 0;
      box-shadow: 2px 2px 8px #0002;
    }
    .navbar-right {
      display: flex;
      gap: 32px;
    }
    .nav-link {
      color: #fff;
      text-decoration: none;
      font-size: 1.1rem;
      font-weight: 500;
      padding: 8px 22px;
      border-radius: 22px;
      transition: background 0.2s, color 0.2s, transform 0.2s;
      position: relative;
    }
    .nav-link:hover, .nav-link:focus {
      background: linear-gradient(90deg, #a259e6 0%, #ffb86b 100%);
      color: #181818;
      transform: scale(1.08);
    }
    main {
      min-height: 90vh;
      display: flex;
      align-items: flex-start;
      justify-content: center;
      background: transparent;
    }
    .orders-container {
      background: rgba(30, 20, 70, 0.92);
      border-radius: 18px;
      box-shadow: 0 8px 32px #0003;
      padding: 36px 24px 24px 24px;
      max-width: 900px;
      width: 100%;
      margin: 48px 0;
      border-left: 8px solid #a259e6;
    }
    .orders-title {
      color: #fff;
      font-size: 2.2rem;
      font-weight: bold;
      margin-bottom: 32px;
      letter-spacing: 1px;
      text-align: left;
      text-shadow: 0 2px 12px #a259e6, 0 1px 0 #2d0b4e;
    }
    .order-row {
      display: flex;
      flex-wrap: wrap;
      justify-content: space-between;
      align-items: center;
      background: #4b2067;
      border-radius: 8px;
      padding: 16px 18px;
      color: #fff;
      font-size: 1.08rem;
      box-shadow: 0 2px 8px #a259e644;
      margin-bottom: 18px;
      gap: 12px;
    }
    .order-label {
      font-weight: bold;
      color: #ffb86b;
      letter-spacing: 1px;
      margin-right: 6px;
    }
    .order-value {
      color: #fff;
      font-weight: 500;
      word-break: break-all;
      margin-right: 18px;
    }
    @media (max-width: 900px) {
      .orders-container {
        max-width: 98vw;
        padding: 18px 4px 18px 4px;
      }
      .order-row {
        flex-direction: column;
        align-items: flex-start;
        font-size: 1rem;
        gap: 6px;
      }
    }
  </style>
</head>
<body>
  <nav class="navbar">
    <div class="navbar-left">USFOODS</div>
    <div class="navbar-right">
      <a href="callRestaurantServlet" class="nav-link">Home</a>
      <a href="cart.jsp" class="nav-link">Cart</a>
      <a href="profile.jsp" class="nav-link">Profile</a>
    </div>
  </nav>
  <main>
    <div class="orders-container">
      <div class="orders-title">My Orders</div>
      
      
      
      <%
         
      List<Order> orders = (List<Order>)request.getAttribute("allorder");
      if (orders != null && !orders.isEmpty()) { 
           for (Order order : orders) { %>
        <div class="order-row">
          <span class="order-label">Order ID:</span> <span class="order-value"><%= order.getOrderId() %></span>
          <span class="order-label">Restaurant ID:</span> <span class="order-value"><%= order.getRestaurantId() %></span>
          <span class="order-label">User ID:</span> <span class="order-value"><%= order.getUserId() %></span>
          <span class="order-label">Order Date:</span> <span class="order-value"><%= order.getOrderDate() %></span>
          <span class="order-label">Status:</span> <span class="order-value"><%= order.getOrderStatus()%></span>
          <span class="order-label">Payment:</span> <span class="order-value"><%= order.getPaymentMode() %></span>
          <span class="order-label">Amount:</span> <span class="order-value"><%= order.getTotalAmount() %></span>
          <span class="order-label">Address:</span> <span class="order-value"><%= order.getAddress() %></span>
        </div>
      <%   }
         } else { %>
        <div class="order-row" style="justify-content:center;">No orders found.</div>
      <% } %>
    </div>
  </main>
</body>
</html> 