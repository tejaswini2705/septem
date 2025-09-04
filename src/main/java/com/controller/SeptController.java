package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class SeptController {
	
	@GetMapping(value="/getSept")
	public String get()
	{
		return "getSep";
	}
	
	@GetMapping(value="/getNov")
	public String getN()
	{
		return "nov";
	}
	
	@GetMapping(value="/getDec")
	public String getD()
	{
		return "Dec";
	}

}
