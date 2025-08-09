<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>USFOODS - Checkout</title>
  <link rel="stylesheet" href="checkout.css">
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
    <div class="checkout-container">
      <h1 class="checkout-title">Checkout</h1>
      <form class="checkout-form" action="callCheckoutServlet" method="Post">
        <label for="address">Delivery Address</label>
        <textarea id="address" name="address" required rows="3" placeholder="Enter your address"></textarea>

        <label for="pincode">Pincode</label>
        <input type="text" id="pincode" name="pincode" required maxlength="6" pattern="[0-9]{6}" placeholder="Enter pincode">

        <label for="payment">Payment Type</label>
        <select id="payment" name="payment" required>
          <option value="">Select payment type</option>
          <option value="phonepay">PhonePe</option>
          <option value="gpay">GPay</option>
          <option value="cash">Cash</option>
          <option value="creditcard">Credit Card</option>
        </select>

        <button type="submit" class="place-order-btn">Place Order</button>
      </form>
    </div>
  </main>
</body>
</html>