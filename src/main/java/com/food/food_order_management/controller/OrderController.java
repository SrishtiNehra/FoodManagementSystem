package com.food.food_order_management.controller;

import com.food.food_order_management.dao.OrderDAO;
import com.food.food_order_management.model.Order;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {
	private final OrderDAO dao = new OrderDAO();

	@GetMapping
	public String createOrder(@RequestBody Order order) {
		boolean created = dao.createOrder(order);
		return created ? "Order Created" : "Failed";
	}

	@GetMapping("/status/{status}")
	public List<Order> getOrderByStatus(@PathVariable String status) {
		return dao.getOrdersByStatus(status);
	}

	@GetMapping("/sorted")
	public List<Order> getSortedOrders() {
		return dao.getSortedOrders();
	}

	@GetMapping("/total")
	public double getTotal() {
		return dao.getTotalOrderValue();
	}
}
