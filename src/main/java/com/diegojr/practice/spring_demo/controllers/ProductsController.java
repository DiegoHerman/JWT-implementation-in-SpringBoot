package com.diegojr.practice.spring_demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.diegojr.practice.spring_demo.models.Product;
import com.diegojr.practice.spring_demo.services.ProductService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class ProductsController {
	@Autowired
	private ProductService prodService;
	
	@GetMapping("/products")
	public List<Product> getProducts(){
		return prodService.getProductsAll();
	}
	
	@GetMapping("/products/{prodId}")
	public ResponseEntity<Product> getProduct(@PathVariable Long prodId) {
		Product prod=prodService.getProduct(prodId);
		return ResponseEntity.ok(prod);
	}
	
	@PutMapping("/products/update")
	public ResponseEntity<Product> updateProduct(@RequestBody Product prod,@RequestParam("id") Long prodId) {
		return ResponseEntity.ok(prodService.updateProduct(prodId,prod)); 
	}
	
	@PostMapping("/products/create")
	public ResponseEntity<Product> addProduct(@RequestBody Product prod){
		return ResponseEntity.status(HttpStatus.CREATED).body(prodService.addProduct(prod));
	}
	@GetMapping("/products/search")
	public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
		return ResponseEntity.ok(prodService.searchProduct(keyword));
	}
	
	@GetMapping("/csrf")
	public CsrfToken getCsrfToken(HttpServletRequest http) {
		return (CsrfToken)http.getAttribute("_csrf");
	}
}
