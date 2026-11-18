package com.jay.basicauth.controller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class BasicAuthController {

	
	@GetMapping("/public")
	public String publicEndPoint()
	{
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String encodedPassword = encoder.encode("123");

        System.out.println(encodedPassword);

		return "this is public end point";
	}
	
	@GetMapping("/private")
	public String privateEndPoint()
	{
		return "this is private end point";
	}
}
