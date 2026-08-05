package com.diegojr.practice.spring_demo.springBootConfig;


import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.diegojr.practice.spring_demo.models.LoginProvider;
import com.diegojr.practice.spring_demo.models.OauthAccount;
import com.diegojr.practice.spring_demo.models.User;
import com.diegojr.practice.spring_demo.repositories.OauthRepository;
import com.diegojr.practice.spring_demo.repositories.UserRepository;


@Service
public class CustomOauth2UserService extends OidcUserService{
	private final UserRepository userRepo;
	private final OauthRepository oauthRepo;
	
	public CustomOauth2UserService(UserRepository userRepo,OauthRepository oauthRepo) {
		this.userRepo=userRepo; 
		this.oauthRepo=oauthRepo;
	}
	
	@Override
	public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
		OidcUser user=super.loadUser(userRequest);
		System.out.print(user);
		String email=user.getEmail();
		String providerId=user.getSubject();
		LoginProvider provider=mapProviderToIssuer(user.getIssuer().toString());
		
		if(email==null) {
			throw new OAuth2AuthenticationException ("Email was not provided by Google");
		}
		
		processOauth2User(email,provider,providerId);
		
		return user;
	}
	
	private LoginProvider mapProviderToIssuer(String issuer) {
		if(issuer.contains("google.com")){
			return LoginProvider.GOOGLE;
		}	
		else if(issuer.contains("githubusercontent")){
			return LoginProvider.GITHUB;
		}
		else {
			throw new OAuth2AuthenticationException("there is no such issuer configured");
		}
	}
	
	private void processOauth2User(String email,LoginProvider provider, String providerId) {
		User existingUser=userRepo.findByEmail(email);
		if(existingUser==null) {
			processNewUser(email,provider,providerId);
		} else {
			addProviderOauth(existingUser,email,provider,providerId);
		}
	}
	
	@Transactional
	private void processNewUser(String email,LoginProvider provider,String providerId) {
		User user=new User();
		OauthAccount oauthUser=new OauthAccount();
		user.setEmail(email);
		user.setName(getUsername(email));
		User savedUser=userRepo.save(user);
		
		if(savedUser==null) {
			throw new OAuth2AuthenticationException ("Saving the user was unsuccessful");
		}
		
		oauthUser.setUser(savedUser);
		oauthUser.setProviderId(providerId);
		oauthUser.setProvider(provider);
		oauthRepo.save(oauthUser);				
	}
	
	private void addProviderOauth(User existingUser,String email,LoginProvider provider, String providerId) {
		OauthAccount findOauthUser=oauthRepo.findByProviderId(providerId);
		if(findOauthUser==null) {
			OauthAccount oauthUser=new OauthAccount();
			oauthUser.setUser(existingUser);
			oauthUser.setProviderId(providerId);
			oauthUser.setProvider(provider);
			
			oauthRepo.save(oauthUser);
		}	
	}
	
	private String getUsername(String gmail) {
		String[] gmailParts=gmail.split("@");
		return gmailParts[0];
	}
}
