package com.tap.servlets;

import java.io.IOException;

import com.tap.daoimplementation.RestaurantDAOImpl;
import com.tap.models.Restaurant;
import com.tap.models.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/callAddRestaurantServlet")
public class AddRestaurantServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		
		HttpSession session = req.getSession();
		User user = (User)session.getAttribute("loggedinuser");
		
		int restaurantid = Integer.parseInt(req.getParameter("restaurantid")); 
		System.out.println(restaurantid);
		String name = req.getParameter("name");
		String address = req.getParameter("address");
		String phone = req.getParameter("phone");
		String cuisinetype = req.getParameter("cuisinetype");
		String deliverytime = req.getParameter("deliverytime");
		int adminuserid = user.getUserid();
		System.out.println(adminuserid);
		String rating = req.getParameter("rating");
		String isactive = req.getParameter("isactive");
		String imagepath = req.getParameter("imagepath");

		Restaurant restaurant = new Restaurant(restaurantid, name, address, phone, cuisinetype, deliverytime, adminuserid, rating, isactive, imagepath);
		System.out.println(restaurant);
		
		RestaurantDAOImpl impl = new RestaurantDAOImpl();
		impl.addRestaurant(restaurant);
		
		
		
		  RequestDispatcher rd = req.getRequestDispatcher("callRestaurantServlet");
		  rd.forward(req, resp);
		 
		
		
	
	
	}
	
	
	
}
