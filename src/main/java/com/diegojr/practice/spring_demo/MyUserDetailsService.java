package com.diegojr.practice.spring_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
	@Autowired
	private UserRepository userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		System.out.println("Searching for: " + username);
		User user=userRepo.findByUsername(username);
		
		if(user==null) {
			System.out.println("Customer not found");
			throw new UsernameNotFoundException("username is not found");
		}
		return user;
	}
}
