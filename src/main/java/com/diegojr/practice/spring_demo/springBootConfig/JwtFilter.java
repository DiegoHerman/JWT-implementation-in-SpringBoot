package com.diegojr.practice.spring_demo.springBootConfig;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;

import com.diegojr.practice.spring_demo.services.JwtService;
import com.diegojr.practice.spring_demo.services.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class JwtFilter extends OncePerRequestFilter{
	@Autowired
	private JwtService jwtService;
	@Autowired
	private MyUserDetailsService myUserDetailsService;
	
	protected void doFilterInternal(
			HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException{
				String authHeader=request.getHeader("Authorization");
				String username=null;
				String token=null;
				
				if(authHeader!=null&&authHeader.startsWith("Bearer")) {
					token=authHeader.substring(7);
					username=jwtService.extractUsername(token);
				}
				if(username!=null&&SecurityContextHolder.getContext().getAuthentication()==null) {
					UserDetails userDetails= myUserDetailsService.loadUserByUsername(username);
					if(jwtService.isTokenValid(token,userDetails)) {
						UsernamePasswordAuthenticationToken authToken=
								new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
						SecurityContextHolder.getContext().setAuthentication(authToken);
					}
				}
				filterChain.doFilter(request,response);
			}
	
}
