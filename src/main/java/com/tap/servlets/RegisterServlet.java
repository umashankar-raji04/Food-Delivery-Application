package com.tap.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.daoimplementation.UserDAOImpl;
import com.tap.models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callRegisterServlet")
public class RegisterServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		String address = req.getParameter("address");
		String role = req.getParameter("role");
		
		
		
		User user = new User(name, username, password, email, phone, address, role, null, null);
		
		resp.setContentType("text/html");
		UserDAOImpl impl = new UserDAOImpl();
		
		int res = impl.addUser(user);
		
		PrintWriter out = resp.getWriter();
		
		
		if(res == 1) {
			out.println("HI "+name+" your registrarion Succesfull");
			resp.sendRedirect("login.html");
		}
		else {
			out.println("HI "+name+" your registrarion unSuccesfull");
			out.println(" because of your wrong credential");
			resp.sendRedirect("register.html");
		}
	
	}
	
}
