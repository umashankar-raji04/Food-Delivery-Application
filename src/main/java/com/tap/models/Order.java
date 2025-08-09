package com.tap.models;

import java.sql.Timestamp;

public class Order {

	private int orderId;
	private int restaurantId;
	private int userId;
	private Timestamp orderDate;
	private Double totalAmount;
	private String orderStatus;
	private String paymentMode;
	private String Address;
	

	
	public Order() {
		super();
	}
	public Order(int restaurantId, int userId, Timestamp orderDate, Double totalAmount, String orderStatus,
			String paymentMode, String address) {
		super();
		this.restaurantId = restaurantId;
		this.userId = userId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.paymentMode = paymentMode;
		Address = address;
	}
	public Order(int orderId, int restaurantId, int userId, Timestamp orderDate, Double totalAmount, String orderStatus,
			String paymentMode, String address) {
		super();
		this.orderId = orderId;
		this.restaurantId = restaurantId;
		this.userId = userId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.paymentMode = paymentMode;
		Address = address;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public Timestamp getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", restaurantId=" + restaurantId + ", userId=" + userId + ", orderDate="
				+ orderDate + ", totalAmount=" + totalAmount + ", orderStatus=" + orderStatus + ", paymentMode="
				+ paymentMode + ", Address=" + Address + "]";
	}
	
	
}
