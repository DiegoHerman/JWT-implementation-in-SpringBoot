package com.diegojr.practice.spring_demo.springBootConfig;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import com.diegojr.practice.spring_demo.models.User;
import com.diegojr.practice.spring_demo.repositories.UserRepository;
import com.diegojr.practice.spring_demo.services.JwtService;
import com.diegojr.practice.spring_demo.services.RefreshTokenService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomOauth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler{
	private final JwtService jwtService;
	private final RefreshTokenService refreshTokenService;
	private final UserRepository userRepo;
	
	public CustomOauth2SuccessHandler(JwtService jwtService,RefreshTokenService refreshTokenService,
			UserRepository userRepo) {
		this.jwtService=jwtService;
		this.refreshTokenService=refreshTokenService;
		this.userRepo=userRepo;
	}
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException{
		OidcUser oidcUser=(OidcUser)authentication.getPrincipal();
		User user=userRepo.findByEmail(oidcUser.getEmail());
		System.out.print(user);
		
		if(user!=null) {
			String accessToken=jwtService.generateAccessToken(user);
			String refreshToken=refreshTokenService.generateNewRefreshToken(user);
			
			Cookie cookie=new Cookie("refreshToken",refreshToken);
			cookie.setHttpOnly(true);
			cookie.setSecure(true);
			cookie.setPath("/");
			cookie.setMaxAge(420);
			response.addCookie(cookie);
			
			String targetUrl=UriComponentsBuilder.fromUriString("http://localhost:8080")
					.queryParam("accessToken", accessToken)
					.build().toUriString();
			response.sendRedirect(targetUrl);
		} else {
			throw new OAuth2AuthenticationException("user was not found");
		}	
		
	}
}
