<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.models.Menu" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>USFOODS - Menu</title>
    <link rel="stylesheet" href="menu.css">
</head>
<body>

<!-- Navbar -->
<div class="navbar">
    <div class="navbar-left">USFOODS</div>
    <div class="navbar-right">
        <a class="nav-link" href="callRestaurantServlet">Home</a>

        <form action="cart.jsp"  class="nav-link" method="post" style="display:inline;">
            <button type="submit" class="nav-link" style="background:none; border:none; cursor:pointer; padding:0;">Cart</button>
        </form>

        <a class="nav-link" href="addmenu.html">Add Menu</a>
        <a class="nav-link" href="callOrderServlet">Orders</a>
        <a class="nav-link" href="profile.jsp">Profile</a>
    </div>
</div>

<h2 class="page-title">Explore Our Menu</h2>

<div class="menu-grid">
<%
    List<Menu> allMenu = (List<Menu>) request.getAttribute("allMenu");
    for(Menu menu : allMenu) {
%>
    <div class="menu-card">
        <img class="menu-img" src="<%= menu.getImagePath() %>" alt="Menu Image">
        <div class="menu-info">
            <h3 class="menu-name"><%= menu.getItemName() %></h3>
            <p class="menu-desc"><%= menu.getDescription() %></p>
            <div class="menu-bottom-row">
                <span class="price">₹<%= menu.getPrice() %></span>
                <span class="rating">⭐ <%= menu.getRating() %></span>
            </div>
            <form action="callCartServlet" method="post" class="menu-form">
                <input type="hidden" name="menuid" value="<%= menu.getMenuId() %>">
                <input type="hidden" name="quantity" value="1">
                <input type="hidden" name="restaurantId" value="<%= menu.getRestaurantId() %>">
                <input type="hidden" name="action" value="add">
                <input type="submit" value="Add to Cart" class="add-btn">
            </form>
        </div>
    </div>
<%
    }
%>
</div>

</body>
</html>






<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page  import="java.util.List"%>
 <%@ page  import="com.tap.models.Menu"%>
    
    
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>USFOODS - Menu</title>
  <link rel="stylesheet" href="menu.css">
</head>
<body>

  <!-- Navbar -->
  <div class="navbar">
    <h1>USFOODS</h1>
      <a class="nav-link" href="callRestaurantServlet">Home</a>
      	<form class="nav-link" action="cart.jsp" method="post" style="display:inline;">
   		<button type="submit" class="nav-link" style="background:none; border:none; cursor:pointer; padding:0;">Cart</button>
		</form>
      	
      
      	
      <a class="nav-link" href="addmenu.html">add Menu</a>
      <a class="nav-link" href="callOrderServlet">Orders</a>
      <a class="nav-link" href="profile.jsp">Profile</a>
  </div>

<% 
	List<Menu> allMenu = (List<Menu>)request.getAttribute("allMenu");
	for(Menu menu : allMenu)
	{
		int restid= menu.getRestaurantId();
		
%>
  

  <div class="menu-card">
  <img src="<%=menu.getImagePath() %>" alt="...">
  <div class="menu-info">
    <h3><%= menu.getItemName() %></h3>
    <p><%= menu.getDescription() %></p>
    <div class="menu-bottom-row">
      <span class="price">₹<%= menu.getPrice()%></span>
      <span class="rating">⭐ <%= menu.getRating() %></span>
    </div>
	<form action="callCartServlet" method="post">
    <input type="hidden" name="menuid" value ="<%=menu.getMenuId()%>">
    <input type="hidden" name="quantity" value="1"> 											
    <input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId()%>">
    <input type="hidden" name="action" value="add">
    <input type="submit" value="Add to Cart">
	</form>
  </div>
</div>
    <%
		}
    %>
   
    
</body>
</html>
 --%>