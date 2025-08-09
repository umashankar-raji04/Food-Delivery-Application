package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoimplementation.OrderDAOImpl;
import com.tap.models.Order;
import com.tap.models.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callOrderServlet")
public class OrderServlet extends HttpServlet{

	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();
		User user = (User)session.getAttribute("loggedinuser");
		int userId = user.getUserid();
		System.out.println("Userid "+userId);
		
		OrderDAOImpl impl = new	OrderDAOImpl();
		
		
		
		List<Order> allorder = impl.getOrder(userId);
		
		for(Order o  : allorder) {
			System.out.println(o);
		}
		
		request.setAttribute("allorder", allorder);
	
		RequestDispatcher rd = request.getRequestDispatcher("order.jsp");
		  
		 rd.forward(request, response);
		
	
	
	}
	
	
	
	
	
}
