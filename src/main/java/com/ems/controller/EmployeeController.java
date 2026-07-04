package com.ems.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ems.service.EmployeeService;

@Controller
@RequestMapping("/emps")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	public EmployeeController() {
		System.out.println("in ctor "+getClass());
	}
	
	@GetMapping("/list")
	public String renderEmployeeListByDeptId(@RequestParam("deptId") int deptId, Model map) {
		System.out.println("in list emps "+map);
		map.addAttribute("emp_list", employeeService.getAllEmployeeByDeptId(deptId));
		return "emps/list";
	}
}
