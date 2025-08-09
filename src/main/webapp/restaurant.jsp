<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.List" %>
<%@ page import = "com.tap.models.Restaurant" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>USFOODS - Restaurants</title>
    <link rel="stylesheet" href="restaurant.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-left">USFOODS</div>
        <div class="navbar-right">
            <a href="callRestaurantServlet" class="nav-link">Home</a>
            <form class="nav-link" action="cart.jsp" method="post" style="display:inline;">
   			 <button type="submit" class="nav-link" style="background:none; border:none; cursor:pointer; padding:0;">Cart</button>
			</form>
            <a href="addrestaurant.html" class="nav-link">Add Restaurant</a>
            <a href="callOrderServlet" class="nav-link">Orders</a>
            <a href="profile.jsp" class="nav-link">Profile</a>
        </div>
    </nav>
    <h1 class="page-title">Restaurants</h1>
    <main>
        <div class="restaurant-grid">
            <%
                List<Restaurant> restaurants = (List<Restaurant>)request.getAttribute("allRestaurant");
                for(Restaurant all : restaurants){
            %>
                  <a href="callMenuServlet?restaurantId=<%=all.getRestaurantId()%>">
                    <button class="restaurant-card">
                        <img src="<%= all.getImagePath() %>" alt="Restaurant Image" class="restaurant-img">
                        <div class="restaurant-info">
                            <div class="restaurant-name"><%= all.getName() %></div>
                            <div class="restaurant-desc"><%= all.getAddress() %></div>
                            <div class="restaurant-cuisine"><%= all.getCuisineType() %></div>
                            <div class="restaurant-meta">
                                <span class="eta"><%= all.getDeliveryTime() %></span>
                                <span class="rating">★ <%= all.getRating() %></span>
                            </div>
                        </div>
                    </button>
                  </a>
                 
                 
            <%
                }
            %>
        </div>
    </main>

   <footer class="footer">
        <div class="footer-content">
            <p>Contact us: <a href="mailto:support@usfoods.com">support@usfoods.com</a></p>
            <p>&copy; 2025 USFOODS. All rights reserved.</p>
        </div>
    </footer>
</body>
</html>










