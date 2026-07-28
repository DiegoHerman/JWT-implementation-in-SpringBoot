package com.diegojr.practice.spring_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	private UserService userService;
	@GetMapping("/customers")
	public ResponseEntity<User> getCustomer(@RequestParam Long id) {
		return ResponseEntity.ok(userService.getUser(id));
	}
	@PostMapping("auth/register")
	public ResponseEntity<String> createUser(@RequestBody User user){
		return ResponseEntity.ok(userService.createUser(user));
	}
	
	@PostMapping("auth/login")
	public ResponseEntity<String> verifyUser(@RequestBody User user){	
		return ResponseEntity.ok(userService.verifyUser(user));
	}
}
