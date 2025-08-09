package com.tap.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import com.tap.daoimplementation.MenuDAOImpl;
import com.tap.models.Cart;
import com.tap.models.CartItem;
import com.tap.models.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callCartServlet")
public class CartServlet  extends HttpServlet {

	
	

	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException  {

		
		HttpSession session = req.getSession();
		
		Cart cart = (Cart)session.getAttribute("cart");
		
		//from cart.jsp it will come
		Integer currentRestaurantID = (Integer)session.getAttribute("restaurantId");
		System.out.println("currentRestaurantID : "+currentRestaurantID);
		
		//if restaurant change close old cart and create new cart		
		int newRestaurantID = Integer.parseInt(req.getParameter("restaurantId"));
		System.out.println("newRestaurantID : "+newRestaurantID);
		
	
		
		//from restaurant.jsp
		if(cart == null || currentRestaurantID != newRestaurantID) {
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("restaurantId", newRestaurantID);
			System.out.println("new cart item created ");
		}
	
		String restaurantIdparam = req.getParameter("restaurantId");
		Integer currentRestaurantId = (Integer)session.getAttribute("restaurantId");
		
		
		if(restaurantIdparam !=null) {
			int newRestaurantId  = Integer.parseInt(restaurantIdparam);
			if(currentRestaurantId   == null || currentRestaurantId !=newRestaurantId) {
				cart = new Cart();
				session.setAttribute("cart", cart);
				session.setAttribute("restaurantId", newRestaurantId);
			}
		}
		
		String action = req.getParameter("action");
		try {
			if("add".equals(action)) {
				addItemToCart(req,cart);
			}
			else if("update".equals(action)) {
				updateCartItem(req,cart);
			}
			else if("remove".equals(action)) {
				removeItemFromCart(req,cart);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		 resp.sendRedirect("cart.jsp"); 
		
	}

	    public void addItemToCart(HttpServletRequest req , Cart cart) throws ClassNotFoundException,SQLException {
	    	int itemId = Integer.parseInt(req.getParameter("menuid"));
	    	int quantity = Integer.parseInt(req.getParameter("quantity"));
	    	
	    	MenuDAOImpl impl = new MenuDAOImpl();
	    	Menu menuItem = impl.getMenu(itemId);
	    	
	    	Double menuPrice =Double.parseDouble(menuItem.getPrice());
	    	
	    	System.out.println("the menu in cart servlet is : " +menuItem);
	    	
	    	if(menuItem != null) {
	    		CartItem item  = new CartItem(
	    		menuItem.getMenuId(),
	    		menuItem.getRestaurantId(),
	    		menuItem.getItemName(),
	    		quantity,
	    		menuPrice);
	    		
	    		cart.addItem(item);
	    	}	
	 
	    	System.out.println("carItem added succesfully");
	    	
	    }

	    // Method to update item quantity in cart
	    public void updateCartItem(HttpServletRequest req , Cart cart) throws ClassNotFoundException,SQLException{
	        int itemId = Integer.parseInt(req.getParameter("itemid"));
	        int quantity = Integer.parseInt(req.getParameter("quantity"));
	        System.out.println(itemId +" "+quantity );
	        
	        cart.updateItem(itemId, quantity);
	    	System.out.println("carItem updated succesfully");

	        
	    }

	    // Method to delete item from cart
	    public void removeItemFromCart(HttpServletRequest req , Cart cart) throws ClassNotFoundException,SQLException{
	        int itemId = Integer.parseInt(req.getParameter("itemid"));
	        cart.removeItem(itemId);
	    	System.out.println("carItem deleted succesfully");

	    }

	  
	
}
