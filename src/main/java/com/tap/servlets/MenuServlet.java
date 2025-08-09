package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoimplementation.MenuDAOImpl;
import com.tap.models.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/callMenuServlet")
public class MenuServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
			String rest = req.getParameter("restaurantId");
			
			int restaurantId=0;
			MenuDAOImpl impl = new MenuDAOImpl();
			
			
			List<Menu> allMenu= null;
			if(rest == null  || rest.equals("null") || rest.trim().isEmpty()) {
				resp.sendRedirect("callRestaurantServlet"); 
			}
			else {
				restaurantId = Integer.parseInt(rest);
				allMenu = impl.getAllMenuByRestaurantId(restaurantId);
			}
			for(Menu all : allMenu)
			{
				System.out.println(all);
			}
			req.setAttribute("allMenu", allMenu);
			/*
			 * req.setAttribute("restid", restaurantId);
			 */			
			
			  HttpSession session = req.getSession(); 
			  session.setAttribute("restid", restaurantId);
			 
		
			RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
			
			rd.forward(req, resp);
			
	
			
			
	}
	
	
}
