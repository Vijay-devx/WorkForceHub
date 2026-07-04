package com.ems;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloWorldController {
	public HelloWorldController() {
		System.out.println("in ctor" + getClass());
	}
	
	@GetMapping("/")
	public String renderHomePage() {
		System.out.println("in render page...");
		return "index";
	}
}
