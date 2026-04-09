package com.example.rest02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
	
	@GetMapping("/")
	public String root() {
		return "index";
	}
	
	@GetMapping("/member/hello")
	public String hello() {
		return "hello";
	}
	
	@GetMapping("/admin/dashboard")
	public String dashboard() {
		return "dashboard";
	}
}
