package com.food.food_order_management.dao;

import com.food.food_order_management.model.Order;
import com.food.food_order_management.model.OrderItem;
import com.food.food_order_management.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
//import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {
	public boolean createOrder(Order order) {
		String sql = "INSERT INTO Orders(CustomerName,OrderDate,Status)VALUES(?,?,?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, order.getCustomerName());
			ps.setDate(2, order.getOrderDate());
			ps.setString(3, order.getStatus());
			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public List<Order> getAllOrders(){
	  List<Order> orders = new ArrayList<>();
	  String sql = "SELECT * FROM Orders";
	  try(Connection con = DBConnection.getConnection();
			  PreparedStatement ps = con.prepareStatement(sql);
			  ResultSet rs = ps.executeQuery()
			  ){
		  while(rs.next()) {
			  Order order = new Order();
			  order.setOrderId(rs.getInt("OrderId"));
			  order.setCustomerName(rs.getString("CustomerName"));
			  order.setOrderDate(rs.getDate("OrderDate"));
			  order.setStatus(rs.getString("Status"));
			  orders.add(order);
		  } catch (Exception e) {
			  e.printStackTrace();
		  }
		  return orders;
	  }

	// FILTER BY STATUS
	public List<Order> getOrderByStatus(String status) {
		List<Order> orders = new ArrayList<>();
		String sql = "SELECT * FROM Orders WHERE Status=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, status);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Order order = new Order();
				order.setOrderId(rs.getInt("OrderId"));
				order.setCustomerName(rs.getString("CustomerName"));
				order.setOrderDate(rs.getDate("OrderDate"));
				order.setStatus(rs.getString("Status"));

				orders.add(order);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return orders;
	}

	// Sort By Order Date Desc
	public List<Order> getSortedOrders(){
		  List<Order> orders = new ArrayList<>();
		  String sql = "SELECT * FROM Orders ORDER BY OrderDate Desc";
		  try(Connection con = DBConnection.getConnection();
				  PreparedStatement ps = con.prepareStatement(sql);ResultSet rs = ps.executeQuery())
{
while(rs.next()) {
	Order order = new Order();
	order.setOrderId(rs.getInt("OrderId"));
	order.setCustomerName(rs.getString("CustomerName"));
	order.setOrderDate(rs.getDate("OrderDate"));
	order.setStatus(rs.getString("Status"));
	orders.add(order);
}	catch(Exception e) {
	e.printStackTrace();
} return orders;
}

//Aggregation query
	public double getTotalOrderValue() {
		String sql = "SELECT SUM(Quantity * Price) AS Total FROM OrderItems";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			if (rs.next()) {
				return rs.getDouble("Total");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;

	}

}
