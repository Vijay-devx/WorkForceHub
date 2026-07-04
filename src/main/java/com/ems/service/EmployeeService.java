package com.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.entities.*;

public interface EmployeeService {
	List<Employee> getAllEmployeeByDeptId(int deptId);
}
