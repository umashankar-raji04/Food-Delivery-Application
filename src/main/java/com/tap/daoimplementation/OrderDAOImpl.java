package com.tap.daoimplementation;

import java.sql.Timestamp; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderDAO;
import com.tap.models.Order;
import com.tap.models.Restaurant;
import com.tap.utility.DBConnection;

public class OrderDAOImpl implements OrderDAO {

	@Override
	public int addOrder(Order order) {
		String sql = "Insert into `order` (`restaurantid`,`userid`,`orderdate`,`totalamount`,`status`,`paymentmode`,`address`) values ( ? , ? , ? , ? , ? , ? , ? )";
		int orderId =0;
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement prepareStatement = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
				){
			prepareStatement.setInt(1, order.getRestaurantId());
			prepareStatement.setInt(2, order.getUserId());
			prepareStatement.setTimestamp(3,order.getOrderDate());
			prepareStatement.setDouble(4,order.getTotalAmount());
			prepareStatement.setString(5,order.getOrderStatus());
			prepareStatement.setString(6,order.getPaymentMode());
			prepareStatement.setString(7,order.getAddress());

			
			int affectedrows = prepareStatement.executeUpdate();
			
			
			
			  if(affectedrows == 0) { 
				  throw new SQLException("creating order failed , no rows affected");
				  } 
			  try(ResultSet generatedkeys = prepareStatement.getGeneratedKeys())
			  {
				  if(generatedkeys.next())
				  {
					   orderId =generatedkeys.getInt(1);
					  }
				  else
				  		{ 
					  throw new SQLException("creating order failed, no ID obtained."); 
				  	}
				  
			  }
			  catch(SQLException e) 
			  {
				  e.printStackTrace();
				  
			  }

			  
			  if(affectedrows == 1) {
					System.out.println("order added to order table successfully");
				}
				else {
					System.out.println("order not added to order table ");
				}
			
		
			  
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return orderId;
	}

	@Override
	public List<Order> getOrder(int userId) {

		ArrayList <Order> orderList = new ArrayList <Order>();
		
		Order order= null;
		
			
		String sql = "select * from `order` where `userid` =  ? ";
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement prepareStatement = connection.prepareStatement(sql);
				){
				
			prepareStatement.setInt(1,userId);
			
			ResultSet result = prepareStatement.executeQuery();
			
			while(result.next()) {
				order = extractOrder(result);
				
				orderList.add(order);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
			
		
		return orderList;
	}
	
	
		
		Order extractOrder(ResultSet result) throws SQLException{
			int orderid = result.getInt("orderId");
			int restaurantid= result.getInt("restaurantId");
			int userid= result.getInt("userId");
			Timestamp orderdate= result.getTimestamp("orderDate");
			Double totalamount= result.getDouble("totalAmount");
			String orderstatus = result.getString("status");
			String paymentmode = result.getString("paymentMode");
			String address = result.getString("Address");
			
			Order order = new Order(orderid, restaurantid, userid, orderdate, totalamount, orderstatus, paymentmode, address);
			return order;
		}
	
	
	

}
