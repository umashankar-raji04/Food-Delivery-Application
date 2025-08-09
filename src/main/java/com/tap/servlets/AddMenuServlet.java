package com.tap.servlets;

import java.io.IOException;

import com.tap.daoimplementation.MenuDAOImpl;
import com.tap.models.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/callAddMenuServlet")
public class AddMenuServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		
		HttpSession session = req.getSession();
		
		
		int menuid = Integer.parseInt(req.getParameter("menuid"));
		int  restaurantId =(int)(session.getAttribute("restid"));
		String itemname = req.getParameter("itemname");
		String description = req.getParameter("description");
		Double price= Double.parseDouble(req.getParameter("price"));
		String isavailable = req.getParameter("isavailable");
		String rating = req.getParameter("rating");
		String imagepath = req.getParameter("imagepath");
		
		Menu menu = new Menu(menuid, restaurantId, itemname, description, description, isavailable, rating, imagepath);
		
		MenuDAOImpl impl = new MenuDAOImpl();
		int res = impl.addMenu(menu);
		
		if(res==1) {
			System.out.println("menu added successfully");
		}
		else {
			System.out.println("menu not added successfully");

		}
		
		
		  RequestDispatcher rd = req.getRequestDispatcher("callRestaurantServlet");
		  rd.forward(req, resp);
		
		
	}	
}
