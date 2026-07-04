package com.ems;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/test")
public class TestController {
	public TestController() {
		System.out.println("in ctor "+getClass());
	}
	
	@GetMapping("/test1")
	public ModelAndView testModelAndView() {
		System.out.println("in test model n view");
		
		return new ModelAndView("display/test1", "server_ts", LocalDateTime.now());
	}
	
	@GetMapping("/test2")
	public String testModelMap(Model modelMap) {
		System.out.println("in test model map"+modelMap);
		modelMap.addAttribute("server_date", LocalDate.now())
		.addAttribute("server_time", LocalTime.now());
		
		return "display/test2";
	}
}
