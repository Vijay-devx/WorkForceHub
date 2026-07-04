package com.ems.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ems.entities.Employee;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<Employee> getAllEmployeeByDeptId(int deptId) {
		return sessionFactory.getCurrentSession()
				.createQuery("select e from Employee e where e.myDepartment.id=:dept_id")
				.setParameter("dept_id",deptId)
				.getResultList();
	}


}
