package com.ems.dao;

import java.util.List;

import com.ems.entities.*;
public interface EmployeeDao {
	List<Employee> getAllEmployeeByDeptId(int deptId);
}
