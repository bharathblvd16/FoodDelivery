package com.tap.model;

import java.sql.Timestamp;

public class Order {

	private int orderId;
	private int userId;
	private int restaurantId;
	private Timestamp orderDate;
	private double totalAmount;
	private String address;
	private String status;
	private String paymentMode; // ✅ NEW FIELD

	// No-arg constructor
	public Order() {
	}

	// Constructor without orderId
	public Order(int userId, int restaurantId, Timestamp orderDate, double totalAmount, String address, String status,
			String paymentMode) {
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.address = address;
		this.status = status;
		this.paymentMode = paymentMode;
	}

	// Constructor with orderId
	public Order(int orderId, int userId, int restaurantId, Timestamp orderDate, double totalAmount, String address,
			String status, String paymentMode) {
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.address = address;
		this.status = status;
		this.paymentMode = paymentMode;
	}

	public Order(int orderId, int userId, int restaurantId, Timestamp orderDate, double totalAmount, String status,
			String paymentMode) {
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
	}

	// ===== Getters & Setters =====

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public Timestamp getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
}