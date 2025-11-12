package com.example.Service;

import java.util.List;



import com.example.Entity.Order;


public interface OrderService {

	
	List<Order > getAllOrders();
	
	Order getOrderById(Long id);
	Order placeOrder (Order order);
	void deleteOrder(Long id);
	
	
}
