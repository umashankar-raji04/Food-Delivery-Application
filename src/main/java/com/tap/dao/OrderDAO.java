package com.tap.dao;

import java.util.List;

import com.tap.models.Order;

public interface OrderDAO {
	
	int addOrder(Order order);
	
	List<Order> getOrder(int userId);
	
}
