package com.example.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Product;
import com.example.Service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")

public class ProductController {

	@Autowired
	private ProductService service;
	
	@GetMapping
	public List<Product> getAll()
	{
		return service.getAllProducts();
		
	}
	
	@GetMapping("/{id}")
	public Product getById(@PathVariable Long id)
	{
		return service.getProductById(id);
		
	}
	
//	@GetMapping("/{id}")
//	public ResponseEntity<Product> getById(@PathVariable Long id) {
//	    Product product = service.getProductById(id);
//	    if (product != null)
//	        return ResponseEntity.ok(product);
//	    else
//	        return ResponseEntity.notFound().build();
//	}

	
	@PostMapping()
	public Product create(@RequestBody Product product)
	{
		return service.addProduct(product);
		
	}
	
	
	@PutMapping("/{id}")
	public Product update(@PathVariable Long id, @RequestBody Product product)
	{
		return service.updateProduct(id, product);
		
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id)
	{
		service.deleteProduct(id);
		return "Product deleted Successfully";
	}
		

}
