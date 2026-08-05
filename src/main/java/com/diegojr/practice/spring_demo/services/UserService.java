package com.diegojr.practice.spring_demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.diegojr.practice.spring_demo.models.User;
import com.diegojr.practice.spring_demo.repositories.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private AuthenticationManager authManager;

	private BCryptPasswordEncoder encoder;
	
	public UserService() {}
	
	public User createUser(User user) {
		encoder=new BCryptPasswordEncoder(10);
		user.setPassword(encoder.encode(user.getPassword()));
		return userRepo.save(user);
	
	}
	
	public boolean verifyUser(User user) {
		Authentication auth=authManager.authenticate(new UsernamePasswordAuthenticationToken(
													user.getUsername(),user.getPassword()));
		
		return auth.isAuthenticated();
	}
}
