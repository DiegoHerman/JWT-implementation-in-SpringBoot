package com.diegojr.practice.spring_demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homepage {

	@RequestMapping("/")
	public String greetUser() {
		return "Welcome to my Spring Boot application";
	}
}
