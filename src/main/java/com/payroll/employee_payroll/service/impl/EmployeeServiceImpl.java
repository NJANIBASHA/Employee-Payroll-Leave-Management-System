package com.payroll.employee_payroll.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payroll.employee_payroll.entity.Employee;
import com.payroll.employee_payroll.repository.EmployeeRepository;
import com.payroll.employee_payroll.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	EmployeeRepository er; 
	
	@Override
	public Employee registerEmployee(Employee e) {
		return er.save(e);
	}

	@Override
	public Employee loginEmployee(String email, String password) {
		
		Employee e=er.findByEmail(email);
		
		if(e!=null && e.getPassword().equals(password)) {
			return e;
		}
		return null;
	}

	@Override
	public Employee getEmployeeById(Long id) {
		return er.findById(id).orElse(null);
	}

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        er.findAll().forEach(list::add);
        return list;
    }

}
