package com.food.food_order_management.model;

import java.sql.Date;
import java.util.List;

public class Order {
	private int orderId;
	private String customerName;
	private Date orderDate;
	private String status;
	private List<OrderItem> items;

	public Order() {

	}

	/*
	 * public Order( int orderId, String customerName, Date orderDate, String
	 * status) { this.orderId = orderId; this.customerName = customerName;
	 * this.orderDate = orderDate; this.status = status; }
	 */
	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrder(Date orderDate) {
		this.orderDate = orderDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<OrderItem> getItems() {
		return items;
	}

	public void setItems(List<OrderItem> items) {
		this.items = items;
	}
}
