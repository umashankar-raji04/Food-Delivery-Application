package com.tap.servlets;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.daoimplementation.OrderDAOImpl;
import com.tap.daoimplementation.OrderItemDAOImpl;
import com.tap.models.Cart;
import com.tap.models.CartItem;
import com.tap.models.Order;
import com.tap.models.OrderItem;
import com.tap.models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callCheckoutServlet")
public class CheckoutServlet extends HttpServlet{
	private OrderDAOImpl orderDAOImpl;
	private OrderItemDAOImpl orderItemDAOImpl;
	@Override
	public void init() {
		orderDAOImpl = new OrderDAOImpl();
	
		 orderItemDAOImpl = new OrderItemDAOImpl();
		 
		
		
	}

	@Override
		protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
			HttpSession session = req.getSession();
			Cart cart = (Cart)session.getAttribute("cart");
			System.out.println(cart);
			User user = (User)session.getAttribute("loggedinuser");
			System.out.println(user);
			if(cart !=null && !cart.getCartItems().isEmpty()) {
				
				String paymentMethod = req.getParameter("payment");
				System.out.println(paymentMethod);
				String address = req.getParameter("address");
				
				Order order = new Order();
				order.setUserId(user.getUserid());
				order.setRestaurantId((int) session.getAttribute("restaurantId"));
				order.setOrderDate(new Timestamp(System.currentTimeMillis()));
				order.setPaymentMode(paymentMethod);
				order.setAddress(address);
				order.setOrderStatus("pending");
				
				
				Double totalAmount = 0.0;
				for(CartItem item : cart.getCartItems().values()) {
					totalAmount += item.getPrice() * item.getQuantity();
				}
				
				order.setTotalAmount(totalAmount);
				
				int orderId = orderDAOImpl.addOrder(order);
				
				for(CartItem item : cart.getCartItems().values()) {
						
						int itemId = item.getId();
						int quantity = item.getQuantity();
						Double price = item.getPrice();
						Double totalPrice  = price*quantity; 
								
						
						OrderItem oi = new OrderItem(orderId,itemId, quantity, totalPrice);
						orderItemDAOImpl.addOrderItem(oi);
					
				}
				
				
				
				
				
				session.removeAttribute("cart");
				session.setAttribute("order",order);
				resp.sendRedirect("confirmation.jsp");
			}
			else {
				resp.sendRedirect("cart.jsp");  //go to cart if no user 
			}
			
		
	}
	
	
	
}
