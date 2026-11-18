package com.jay.jwtauth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jay.jwtauth.entity.AuthRequest;
import com.jay.jwtauth.util.JWTUtil;

import ch.qos.logback.classic.Logger;

@RestController
@RequestMapping("/jwt")
public class JWTAuthController {

	@Autowired
	AuthenticationManager authManager;
	
	
	@Autowired
	private JWTUtil jwtutil;
	@PostMapping("/authenticate")
	public String generateToken(@RequestBody AuthRequest authRequest)
	{
		System.out.println("inside /jwt/authenticate");
		try {
			
			authManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
			
			return jwtutil.generateToken(authRequest.username);
			
			
		} catch (Exception e) {
			
			throw e;
		}
		
		
		
		
	}
}
