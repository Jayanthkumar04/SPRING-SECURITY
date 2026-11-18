package com.jay.jwtauth.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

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
}
