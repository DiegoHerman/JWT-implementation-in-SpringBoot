package com.diegojr.practice.spring_demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.diegojr.practice.spring_demo.models.AccessAndRefreshDto;
import com.diegojr.practice.spring_demo.models.RefreshToken;
import com.diegojr.practice.spring_demo.models.User;
import com.diegojr.practice.spring_demo.services.JwtService;
import com.diegojr.practice.spring_demo.services.RefreshTokenService;
import com.diegojr.practice.spring_demo.services.UserService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class UserController {
	@Autowired
	private UserService userService;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private RefreshTokenService refreshTokenService;
	
	private String REFRESH_COOKIE="refreshToken";
	
	@PostMapping("auth/signup")
	public ResponseEntity<String> createUser(@RequestBody User user,HttpServletResponse response){
		String newAccessToken;
		String newRefreshToken;
		
		User createdUser=userService.createUser(user);
		if(createdUser!=null){
			newAccessToken=jwtService.generateAccessToken(createdUser);
			newRefreshToken=refreshTokenService.generateNewRefreshToken(createdUser );
			
			response.addCookie(newRefreshCookie(newRefreshToken));
			return ResponseEntity.ok(newAccessToken);
		} else {
			return ResponseEntity.status(400).build();
		}
		
	}
	
	@PostMapping("auth/login")
	public ResponseEntity<String> verifyUser(@RequestBody User user,HttpServletResponse response){	
		String newAccessToken;
		String newRefreshToken;
		if(userService.verifyUser(user)){
			newAccessToken=jwtService.generateAccessToken(user);
			newRefreshToken=refreshTokenService.generateNewRefreshToken(user);
		
			response.addCookie(newRefreshCookie(newRefreshToken));
			return ResponseEntity.ok(newAccessToken);
		} else {
			return ResponseEntity.status(400).build();
		}
	}
	
	@PostMapping("auth/refresh")
	public ResponseEntity<String> refreshToken(HttpServletRequest request,HttpServletResponse response){
		String oldRefreshToken=getRefreshCookie(request);
		if(oldRefreshToken!=null) {
			RefreshToken newRefreshToken=refreshTokenService.rotate(oldRefreshToken);
			String accessToken=jwtService.generateAccessToken(newRefreshToken.getUser());
			response.addCookie(newRefreshCookie(newRefreshToken.getRefreshToken()));
			return ResponseEntity.ok(accessToken);
		} else {
			return ResponseEntity.status(400).build();
		}	
	}
	
	private Cookie newRefreshCookie(String refreshToken) {
		Cookie cookie=new Cookie(REFRESH_COOKIE,refreshToken);
		cookie.setHttpOnly(true);
		cookie.setSecure(true);
		cookie.setPath("/");
		cookie.setMaxAge(420);
		return cookie;
	}
	
	private String getRefreshCookie(HttpServletRequest request) {
		Cookie[] cookies=request.getCookies();
		for(Cookie cookie: cookies) {
			if(cookie.getName().equals(REFRESH_COOKIE)) {
				return cookie.getValue();
			}
		}
		return null;
	}
}
