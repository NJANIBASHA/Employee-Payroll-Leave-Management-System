package com.payroll.employee_payroll.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payroll.employee_payroll.entity.Employee;
import com.payroll.employee_payroll.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	@Autowired
	private EmployeeService es;

 
	@PostMapping("/register")
	public Employee register(@RequestBody Employee employee) {
		return es.registerEmployee(employee);
	}
	
	@PostMapping("/login")
	public Employee login(@RequestBody Employee employee) {
		return es.loginEmployee(employee.getEmail(), employee.getPassword());
	}
	
	@GetMapping
	public List<Employee>getAll() {
		return es.getAllEmployees(); 
	}
	
	@GetMapping("/{id}")
	public Employee getByID(@PathVariable Long id) {
		return es.getEmployeeById(id);
	}
	
}
