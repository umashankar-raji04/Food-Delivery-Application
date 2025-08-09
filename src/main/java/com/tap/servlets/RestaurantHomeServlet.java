package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoimplementation.RestaurantDAOImpl;
import com.tap.models.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callRestaurantServlet")
public class RestaurantHomeServlet extends HttpServlet{

	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RestaurantDAOImpl impl = new RestaurantDAOImpl();
		
		List<Restaurant> allRestaurant = impl.getAllRestaurant();
		
		for(Restaurant res : allRestaurant) {
			
			System.out.println(res);
		}
		
		req.setAttribute("allRestaurant", allRestaurant);
		

		RequestDispatcher rd = req.getRequestDispatcher("restaurant.jsp");
		  
		rd.forward(req, resp);
		 
		
		
		
	}
}
