package com.jay.jwtauth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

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
	public String generateToken(@RequestBody AuthRequest authRequest) {
		System.out.println("inside /jwt/authenticate");
		try {

			authManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));

			System.out.println("Username and password authenticated successfully");

			return jwtutil.generateToken(authRequest.username);


		} catch (Exception e) {
			System.out.println("AUTHENTICATION FAILED");
			e.printStackTrace();
			throw e;
		}

	}
	@GetMapping("/get")
	public String getMapping()
	{
		return "reading...";
	}

		@PostMapping("/add")
		public String addProduct(@RequestBody String name)
		{
			return "product is added";
	    }

		@DeleteMapping("/delete")
	   public String deleteProduct()
		{
			return "product is deleted";
		}



}
