package com.diegojr.practice.spring_demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.diegojr.practice.spring_demo.models.Order;
import com.diegojr.practice.spring_demo.models.OrderItems;
import com.diegojr.practice.spring_demo.models.Product;
import com.diegojr.practice.spring_demo.models.User;
import com.diegojr.practice.spring_demo.repositories.OrderRepository;
import com.diegojr.practice.spring_demo.repositories.ProductRepository;
import com.diegojr.practice.spring_demo.repositories.UserRepository;

@Service
public class OrderService {
	@Autowired
	OrderRepository orderRepo;
	@Autowired
	UserRepository userRepo;
	@Autowired
	ProductRepository productRepo;
	
	@Transactional
	public Order createOrder(Long id, Order order) {
		User customer=userRepo.findById(id)
		.orElseThrow(()->new RuntimeException("Customer was not found with id: "+id));
		
		order.setCustomer(customer);
		for(OrderItems orderItem: order.getOrderItems()) {
			Product prod=productRepo.findById(orderItem.getProduct().getId())
					.orElseThrow(()->new RuntimeException("Product does not match id "+ orderItem.getProduct().getId()));
			orderItem.setProduct(prod);
		}
		return orderRepo.save(order);
	}
	
	public Order getOrder(Long id) {
		return orderRepo.findById(id).
		orElseThrow(()->new RuntimeException("Order could not be found with id: "+id));
	}
}
