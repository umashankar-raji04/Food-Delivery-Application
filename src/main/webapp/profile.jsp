<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.tap.models.User" %>
<%@ page import="com.tap.daoimplementation.UserDAOImpl" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>USFOODS - Profile</title>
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
      align-items: center;
      justify-content: center;
      background: transparent;
    }
    .profile-container {
      background: rgba(30, 20, 70, 0.92);
      border-radius: 18px;
      box-shadow: 0 8px 32px #0003;
      padding: 48px 36px 36px 36px;
      max-width: 420px;
      width: 100%;
      margin: 48px 0;
      border-left: 8px solid #a259e6;
    }
    .profile-title {
      color: #fff;
      font-size: 2.2rem;
      font-weight: bold;
      margin-bottom: 32px;
      letter-spacing: 1px;
      text-align: left;
      text-shadow: 0 2px 12px #a259e6, 0 1px 0 #2d0b4e;
    }
    .profile-details {
      display: flex;
      flex-direction: column;
      gap: 18px;
    }
    .profile-row {
      display: flex;
      justify-content: space-between;
      align-items: center;
      background: #4b2067;
      border-radius: 8px;
      padding: 12px 18px;
      color: #fff;
      font-size: 1.08rem;
      box-shadow: 0 2px 8px #a259e644;
    }
    .profile-label {
      font-weight: bold;
      color: #ffb86b;
      letter-spacing: 1px;
    }
    .profile-value {
      color: #fff;
      font-weight: 500;
      word-break: break-all;
    }
    @media (max-width: 600px) {
      .profile-container {
        padding: 24px 8px 24px 8px;
        max-width: 98vw;
      }
      .navbar {
        flex-direction: column;
        height: auto;
        padding: 12px 8px;
        gap: 8px;
      }
      .navbar-left {
        font-size: 1.2rem;
        padding: 6px 12px;
      }
      .navbar-right {
        gap: 12px;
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
      
    </div>
  </nav>
  <%
  	User user = (User)session.getAttribute("loggedinuser");
  /* //User user = (User) request.getAttribute("user");  */
%>
  <main>
    <div class="profile-container">
      <h1 class="profile-title">My Profile</h1>
      <div class="profile-details">
        <div class="profile-row"><span class="profile-label">User ID:</span> <span class="profile-value"><%= user != null ? user.getUserid() :"user is null" %></span></div>
        <div class="profile-row"><span class="profile-label">Name:</span> <span class="profile-value"><%= user != null ? user.getName() : "" %></span></div>
        <div class="profile-row"><span class="profile-label">Username:</span> <span class="profile-value"><%= user != null ? user.getUsername() : "" %></span></div>
        <div class="profile-row"><span class="profile-label">Email:</span> <span class="profile-value"><%= user != null ? user.getEmail() : "" %></span></div>
        <div class="profile-row"><span class="profile-label">Phone:</span> <span class="profile-value"><%= user != null ? user.getPhone() : "" %></span></div>
        <div class="profile-row"><span class="profile-label">Address:</span> <span class="profile-value"><%= user != null ? user.getAddress() : "" %></span></div>
        <div class="profile-row"><span class="profile-label">Role:</span> <span class="profile-value"><%= user != null ? user.getRole() : "" %></span></div>
      </div>
    </div>
  </main>
</body>
</html> </html>