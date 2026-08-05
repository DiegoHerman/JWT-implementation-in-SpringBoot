package com.diegojr.practice.spring_demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.diegojr.practice.spring_demo.models.Order;
import com.diegojr.practice.spring_demo.services.OrderService;

@RestController
public class OrderController {
	@Autowired
	OrderService orderService;
	@PostMapping("/order")
	public ResponseEntity<Order> createOrder(@RequestParam Long id,@RequestBody Order order) {
		return ResponseEntity.ok(orderService.createOrder(id, order));
	}
	@GetMapping("/order")
		public ResponseEntity<Order> getOrder(@RequestParam Long id) {
			return ResponseEntity.ok(orderService.getOrder(id));
		}
}
