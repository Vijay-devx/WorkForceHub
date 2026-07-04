package com.ems.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ems.entities.Department;

@Repository
public class DepartmentDaoImpl implements DepartmentDao {
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<Department> getAllDepartments() {
		return sessionFactory.getCurrentSession()
				.createQuery("select d from Department d", Department.class)
				.getResultList();
	}

}
