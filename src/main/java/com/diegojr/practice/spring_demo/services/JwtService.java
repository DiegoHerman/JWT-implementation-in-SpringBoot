package com.diegojr.practice.spring_demo.services;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.diegojr.practice.spring_demo.models.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	@Value("${jwt-secretKey}")
	private String secretKey;
	
	private SecretKey getKey() {
		byte[] decodedKey=Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(decodedKey);
	}
	
	public String generateAccessToken(User user) {
		Map<String,Object> claims=new HashMap<>();
		claims.put("id",user.getId());
		claims.put("role",user.getAuthorities());
		
		return Jwts.builder()
					.subject(user.getUsername())
					.claims(claims)
					.issuedAt(new Date())
					.expiration(new Date(System.currentTimeMillis()+2*60*1000))
					.signWith(getKey())
					.compact();	
	}
	 public String extractUsername(String token) {
	        return extractClaim(token, Claims::getSubject);
	    }
	 public Long extractId(String token) {
		 return extractClaim(token,claims->claims.get("id",Long.class));
	 }

	    public boolean isTokenValid(String token, UserDetails userDetails) {
	        final String username = extractUsername(token);
	        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
	    }

	    private boolean isTokenExpired(String token) {
	        return extractClaim(token, Claims::getExpiration).before(new Date());
	    }

	    private <T> T extractClaim(String token, Function<Claims, T> resolver) {
	        Claims claims = Jwts.parser().verifyWith(getKey()).build()
	                .parseSignedClaims(token).getPayload();
	        return resolver.apply(claims);
	    }

}
