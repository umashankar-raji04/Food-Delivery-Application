package com.tap.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.tap.dao.OrderItemDAO;
import com.tap.models.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

	@Override
	public void addOrderItem(OrderItem orderItem) {
		
		String sql = "Insert into `orderitem` (`orderid`,`menuid`,`quantity`,`totalamount`) values ( ? , ? , ? , ?  )";
		
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement prepareStatement = connection.prepareStatement(sql);
				){
			
			prepareStatement.setInt(1,orderItem.getOrderId());
			prepareStatement.setInt(2, orderItem.getMenuId());
			prepareStatement.setInt(3, orderItem.getQuantity());
			prepareStatement.setDouble(4,orderItem.getTotalAmount());
			
			int affectedrows = prepareStatement.executeUpdate();
			if(affectedrows == 1) {
				System.out.println("orderitem added successfully");
			}
			else {
				System.out.println("orderitem not added succesfully");
			}
			
		
	} catch (SQLException e) {
		e.printStackTrace();
	}

	}
}