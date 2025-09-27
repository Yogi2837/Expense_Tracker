package com.YogiTest.ExpenseTracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
	@GetMapping("/")
	public String testApi() {
		return "API Call HIt";
	}
	
	@GetMapping("/api")
	public String testApi1() {
		return "API Call HIt";
	}

}
