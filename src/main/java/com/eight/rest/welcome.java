package com.eight.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class welcome
{
	@GetMapping("/welcome")
	public String welcome()
	{
		return "welcome ";
	}
	
	
	
	@GetMapping("/user")
	public String user()
	{
		return "WelcomE UseR";
	}
	
	
	@GetMapping("/admin")
	public String admin()
	{
		return "WelcomE AdmiN";
	}
	
}




