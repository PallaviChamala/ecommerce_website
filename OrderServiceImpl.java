package com.example.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Entity.Order;
import com.example.Entity.Product;
import com.example.Repo.OrderRepository;
import com.example.Repo.ProductRepository;
import com.example.Service.OrderService;

@Service
public class OrderServiceImpl  implements OrderService{

	@Autowired
	private OrderRepository Orepo;
	
	@Autowired
	private ProductRepository Prepo;
	

	@Override
	public List<Order> getAllOrders() {
		// TODO Auto-generated method stub
		return Orepo.findAll();
	}

	@Override
	public Order getOrderById(Long id) {
	
		// TODO Auto-generated method stub
		return Orepo.findById(id).orElse(null);
	}

	@Override
	public Order placeOrder(Order order) {
		// Cal total price based on product proices
		double total = 0.0;
		for(Product p : order.getProducts())
		{
			Product prod = Prepo.findById(p.getId()).orElse(null);
			if(prod != null)
			{
				total = total + prod.getPrice();
			}
		}
		order.setTotalAmount(total);
		
		return Orepo.save(order);
	}

	@Override
	public void deleteOrder(Long id) {
		// TODO Auto-generated method stub
		Orepo.deleteById(id);
	}
	
}
