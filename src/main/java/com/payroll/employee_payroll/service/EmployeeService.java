package com.payroll.employee_payroll.service;

import java.util.List;

import com.payroll.employee_payroll.entity.Employee;

public interface EmployeeService {
	
	Employee registerEmployee(Employee e);
	
	Employee loginEmployee(String email,String password);
	
	Employee getEmployeeById(Long id);
	
	List<Employee> getAllEmployees();
}
