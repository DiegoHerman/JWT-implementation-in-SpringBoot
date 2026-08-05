package com.diegojr.practice.spring_demo.springBootConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig{
	@Autowired
	private UserDetailsService customerDetailsService;
	@Autowired
	private JwtFilter jwtFilter;
	@Autowired
	private CustomOauth2UserService customOauth2Service;
	@Autowired
	private CustomOauth2SuccessHandler successHandler;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.csrf(csrf->csrf.disable())
			.authorizeHttpRequests(request->request
											.requestMatchers("/auth/register",
															"/auth/login",
															"/auth/refresh")
											.permitAll()
											.requestMatchers("/api/products/update",
																"/api/products/create")
											.hasRole("ADMIN")
											.anyRequest().authenticated())
											.formLogin(Customizer.withDefaults())
											.oauth2Login(oauth2->oauth2.userInfoEndpoint(userInfo->userInfo.oidcUserService(customOauth2Service))
																		.successHandler(successHandler))
											.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
											.addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);
			
		return http.build();
	}
	
	@Bean
	public AuthenticationProvider authProvider() {
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(customerDetailsService);
		provider.setPasswordEncoder(new BCryptPasswordEncoder(10));
		return provider;
	}
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();	
	}
}
