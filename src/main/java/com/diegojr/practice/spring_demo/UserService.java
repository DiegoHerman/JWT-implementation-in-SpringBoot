package com.diegojr.practice.spring_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private AuthenticationManager authManager;
	@Autowired
	private JwtService jwtService;
	private BCryptPasswordEncoder encoder;
	
	public UserService() {}
	
	public User getUser(Long id) {
		return userRepo.findById(id).
				orElseThrow(()->new RuntimeException("Could not find customer with id: "+id));
	}
	public String createUser(User user) {
		encoder=new BCryptPasswordEncoder(10);
		user.setPassword(encoder.encode(user.getPassword()));
		return jwtService.generateToken(userRepo.save(user));
	}
	
	public String verifyUser(User user) {
		Authentication auth=authManager.authenticate(new UsernamePasswordAuthenticationToken(
													user.getUsername(),user.getPassword()));
		
		if(auth.isAuthenticated()) {
			return jwtService.generateToken(user);
		} else {
			return null;
		}
	}
}
