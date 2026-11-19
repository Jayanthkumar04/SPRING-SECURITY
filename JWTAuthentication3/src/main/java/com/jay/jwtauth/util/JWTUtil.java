package com.jay.jwtauth.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.jay.jwtauth.entity.User;
import com.jay.jwtauth.service.AuthService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

	
	private final String SECRET = "Q1234567891011121314151617181920";
	private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
	
	private final long EXPIRATION_TIME=1000*60*60;
	
	
	public String generateToken(String username)
	{
	
		return Jwts.builder().setSubject(username).expiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
							 .signWith(key,SignatureAlgorithm.HS256 )
							 .compact();
	}
	
	
	public String extractUsername(String token)
	{
		return extractClaims(token).getSubject();
	}
	
	public boolean validateToken(UserDetails user,String username,String token)
	{
		return username.equals(user.getUsername()) && !isTokenExpired(token); 
	}
	
	private boolean isTokenExpired(String token) {
		// TODO Auto-generated method stub
		return extractClaims(token).getExpiration().before(new Date());
	}


	private Claims extractClaims(String token)
	{
		return Jwts.parser()
					.setSigningKey(key)
					.build()
					.parseClaimsJws(token).
					getBody();
	}
	
	
	
}
