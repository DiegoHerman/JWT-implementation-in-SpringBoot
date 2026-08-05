package com.diegojr.practice.spring_demo.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.diegojr.practice.spring_demo.models.Product;
import com.diegojr.practice.spring_demo.repositories.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository prodRepo;
	
	public ProductService() {}
	
	public Product addProduct(Product prod) {
		Product savedProd=prodRepo.save(prod);	
		return savedProd;
	}
	public Product getProduct(Long id) {		
		return prodRepo.findById(id)
				.orElseThrow(()->new RuntimeException("Could not find product with id: "+id));
	}
	public List<Product> getProductsAll(){
		return prodRepo.findAll();
	}
	public Product updateProduct(Long id,Product prod) {	
		Product savedProd=prodRepo.findById(id)
				.orElseThrow(()->new RuntimeException("The product doesn't exist with id: "+id));
		
		if(prod.getName()!=null) {
			savedProd.setName(prod.getName());
		}
		if(prod.getDescription()!=null) {
			savedProd.setDescription(prod.getDescription());
		}		
		if(prod.getPrice()!=null) {
			if(prod.getPrice()<0) {
				throw new RuntimeException("Price cannot be negative");
			}
			savedProd.setPrice(prod.getPrice());
		}
		return prodRepo.save(savedProd);
	}
	
	public List<Product> searchProduct(String keyword) {
		return prodRepo.searchProductsByKeyword(keyword);
	}
}
