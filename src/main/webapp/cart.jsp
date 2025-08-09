<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import = "com.tap.models.Cart" %>
    <%@ page import = "com.tap.models.User" %>
    <%@ page import = "com.tap.models.CartItem" %>
 <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>USFOODS - Cart</title>
  <link rel="stylesheet" href="cart.css">
</head>
<body>
  
   <nav class="navbar">
    <div class="navbar-left">USFOODS</div>
    <div class="navbar-right">
      <a href="callRestaurantServlet" class="nav-link">Home</a>
      <a href="callOrderServlet" class="nav-link">Orders</a>
      <a href="profile.jsp" class="nav-link">Profile</a>
    </div>
  </nav>
  
  
  <main>
  <h1>Your Cart</h1>
    <div class="cart-container">
	<% 
	Cart cart = (Cart)session.getAttribute("cart");
	Integer restaurantId = (Integer) session.getAttribute("restaurantId");
	
	if(cart!= null && !cart.getCartItems().isEmpty()){
		for(CartItem item : cart.getCartItems().values()){
	
	%>
      <div class="item-card">
        <div class="item-left">
          <div class="item-name">ItemName: <%= item.getName() %></div>
        </div>
        <div class="item-right">
          <div class="item-price">Price: ₹<%= item.getPrice() %></div>
          <div class="item-qty-row">
            <div class="item-qty-row">Quantity: 
                <form method="post" action="callCartServlet" style="display:inline;">
                    <input type="hidden" name="itemid" value="<%= item.getId() %>">
                    <input type="hidden" name="action" value="update">
					<input type="hidden" name="restaurantId" value="<%=session.getAttribute("restaurantId")%>">         	
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
                    <button class="qty-btn" type="submit" <% if (item.getQuantity() == 1) { %>disabled<% } %>>−</button>
                </form>
                
                <span class="qty-value"><%= item.getQuantity() %></span>

                
                <form method="post" action="callCartServlet" style="display:inline;">
                    <input type="hidden" name="action" value="update">
					<input type="hidden" name="restaurantId" value="<%=session.getAttribute("restaurantId")%>">         	
                    <input type="hidden" name="itemid" value="<%= item.getId()%>">
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                    <button class="qty-btn" type="submit">+</button>
                </form>
                
            </div>
          </div>
          <div class="item-total">Amount: <%= cart.getItemPrice(item.getPrice(), item.getQuantity())%></div>

         	<form action="callCartServlet" method="post">
         	<input type="hidden" name="itemid" value="<%= item.getId() %>">
         	<input type="hidden" name="restaurantId" value="<%=session.getAttribute("restaurantId")%>">         	
         	<input type="hidden" name="action" value="remove">
         	 <button class="remove-btn">Remove</button>
         	</form>
        </div>
      </div>
      
      <%
                } 
		%>
		
			<div class="total">Grand Total: ₹<%= cart.getTotalPrice()%></div>
			
			
			<form class="cart-actions" action="callMenuServlet">
            <div >
			<input type="hidden" name="restaurantId" value="<%=session.getAttribute("restaurantId")%>">         	
			<input type="submit" value="Add More Item" class="cart-action-btn">
			
			</div>
			</form>
			
			
          <%  
          } else {
        	%>
            <form class="cart-actions" action="callRestaurantServlet">
            <h2>Your cart is empty.</h2>
            <div>
			<input type="hidden" name="restaurantId" value="<%=session.getAttribute("restaurantId")%>">         	
			<input type="submit" value="Add More Item" class="cart-action-btn">
			
			</div>
			</form>
        <%
            }
        %>
	<%
	if(session.getAttribute("cart")!= null){
	%>
 	<form class="cart-actions" action="checkout.jsp" method="post">
      <div class="checkout-btn" >
      <input type="submit" value="Proceed To Checkout" class="cart-action-btn checkout-btn">
      </div>
      </form>
      <%
      }
      
      %>
    </div>
  </main>
</body>
</html> 