package com.tap.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import com.tap.daoimplementation.UserDAOImpl;
import com.tap.models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/callLoginServlet")
public class LoginServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Scanner sc = new Scanner(System.in);

		
		String newUsername = req.getParameter("username");
		String newPassword = req.getParameter("password");
	
		
		  Cookie c1 = new Cookie("username",newUsername);
		   Cookie c2 = new Cookie("password",newPassword);
		  
		  resp.addCookie(c1); 
		  resp.addCookie(c2);
		  
		 
		resp.setContentType("text/html");
		HttpSession session = req.getSession();
		
		UserDAOImpl impl = new UserDAOImpl();
		
		User user = impl.getUserByName(newUsername);
		
		int userId = user.getUserid();
		
		session.setAttribute("loggedinuser", user);

		
		String oldUsername = user.getUsername();
		String oldPassword = user.getPassword();

		
		PrintWriter out = resp.getWriter();
		  
		  
		  if(newUsername.equals(oldUsername) && (newPassword.equals(oldPassword))) 
		  {
			  resp.sendRedirect("callRestaurantServlet"); 
		  }
		  else
		  {
			  out.println("Wrong crendital try again"); 
			  resp.sendRedirect("login.html"); 
		  }
		 

	
		
	
	}
}
