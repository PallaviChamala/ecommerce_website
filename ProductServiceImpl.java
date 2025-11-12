package com.example.ServiceImple;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Entity.Product;
import com.example.Repo.ProductRepository;
import com.example.Service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	
	@Autowired
	private ProductRepository Prepo;
	
	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return Prepo.findAll();
	}

	@Override
	public Product getProductById(Long id) {
		Optional<Product> product = Prepo.findById(id);
		
		return product.orElse(null);
		
	}

	@Override
	public Product addProduct(Product product) {
		// TODO Auto-generated method stub
		return Prepo.save(product);
	}

	@Override
	public Product updateProduct(Long id, Product uproduct) {
		
		Product existing = Prepo.findById(id).orElse(null);
		if(existing != null)
		{
			existing.setName(uproduct.getName());
			existing.setPrice(uproduct.getPrice());
			existing.setDesciption(uproduct.getDesciption());
			existing.setCategory(uproduct.getCategory());
			return Prepo.save(existing);
			
		}
		return null;
	}

	@Override
	public void deleteProduct(Long id) {
		// TODO Auto-generated method stub
		Prepo.deleteById(id);
	}
	
}
