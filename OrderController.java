package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Order;
import com.example.Service.OrderService;



@RestController

@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

	
	@Autowired
	private OrderService orderService;
	
	@GetMapping
	public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
	
	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
	
	@PostMapping
	public Order placeOrder(@RequestBody Order order) {
        return orderService.placeOrder(order);
    }
	
	
	
	@DeleteMapping("/{id}")
	public String deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return "Order deleted successfully";
    }
	

	
}
