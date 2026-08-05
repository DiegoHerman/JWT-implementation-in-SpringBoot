package com.diegojr.practice.spring_demo.services;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.diegojr.practice.spring_demo.models.RefreshToken;
import com.diegojr.practice.spring_demo.models.RefreshTokenStatus;
import com.diegojr.practice.spring_demo.models.User;
import com.diegojr.practice.spring_demo.repositories.RefreshTokenRepository;

@Service
public class RefreshTokenService {
	@Autowired
	private final RefreshTokenRepository refreshTokenRepo;
	@Autowired
	private final UserDetailsService userDetailsService;
	
	public RefreshTokenService(RefreshTokenRepository refreshTokenRepo,MyUserDetailsService userDetailsService) {
		this.refreshTokenRepo=refreshTokenRepo;
		this.userDetailsService=userDetailsService;
	}
	
	private String hash(String token) {
		MessageDigest md;
		try {
			md = MessageDigest.getInstance("SHA-256");
			byte[] bytes=md.digest(token.getBytes());
			return Base64.getEncoder().encodeToString(bytes);
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			throw new IllegalStateException("SHA-256 not available "+ e);
		}	
	}
	
	public String generateNewRefreshToken(User user) {
		String newRefreshToken=issueRefreshToken();
		String hashedToken=hash(newRefreshToken);
		
		User foundUser=(User)userDetailsService.loadUserByUsername(user.getEmail());
		RefreshToken refreshTokenObj=new RefreshToken(hashedToken,foundUser,null);
		RefreshToken savedTokenObj=refreshTokenRepo.save(refreshTokenObj);
		if(savedTokenObj!=null) {
			return newRefreshToken;
		} else {
			return null;
		}
	}
	
	private String issueRefreshToken() {
		SecureRandom random=new SecureRandom();
		byte[] bytes=new byte[64];
		random.nextBytes(bytes);
		return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
	}
	
	public RefreshToken rotate(String token) {
		String hashedToken=hash(token);
		RefreshToken oldRefreshTokenObj=refreshTokenRepo.findByToken(hashedToken);
		if(oldRefreshTokenObj!=null) {
			if(oldRefreshTokenObj.getOldRefreshToken()==null&&oldRefreshTokenObj.getStatus()!=RefreshTokenStatus.REVOKED) {
				if(oldRefreshTokenObj.isExpired()) {
					oldRefreshTokenObj.setStatus(RefreshTokenStatus.EXPIRED);
					refreshTokenRepo.save(oldRefreshTokenObj);
					throw new RefreshTokenExpiredException("Token is already expired");
				}
				
				String newRefreshToken=issueRefreshToken();
				String hashedNewRefreshToken=hash(newRefreshToken);
				RefreshToken newRefreshTokenObj=new RefreshToken(hashedNewRefreshToken,oldRefreshTokenObj.getUser(),null);
				
				oldRefreshTokenObj.setOldRefreshToken(hashedNewRefreshToken);
				oldRefreshTokenObj.setStatus(RefreshTokenStatus.REVOKED);
				
				refreshTokenRepo.save(oldRefreshTokenObj);
				return refreshTokenRepo.save(newRefreshTokenObj);
			} else {
				revokeAllUserTokens(oldRefreshTokenObj.getUser());
				throw new RefreshTokenReuseException("Detected a reused Token for user with id "+oldRefreshTokenObj.getUser().getId());
			}
		}	else {
			throw new TokenNotFoundException("Token is not found");
		}							
	}
	
	public void revokeAllUserTokens(User user) {
		refreshTokenRepo.revokeAllUserTokens(user);
	}
	
	public static class TokenNotFoundException extends RuntimeException{
		private static final long serialVersionUID = 1L;

		public TokenNotFoundException(String message) {super(message); }
	}
	
	public static class RefreshTokenReuseException extends RuntimeException{
		private static final long serialVersionUID = 1L;

		public RefreshTokenReuseException(String message) {super(message);}
	}
	
	public static class RefreshTokenExpiredException extends RuntimeException{
		private static final long serialVersionUID = 1L;

		public RefreshTokenExpiredException(String message) {super(message);}
	}

}
