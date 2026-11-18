package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/filter")
public class TestController {

	@GetMapping("/api")
	
	public String wish()
	{
		System.out.println("test controller wish()");
		return "HI WELCOME TO SPRING SECURITY";
	}
	
}
