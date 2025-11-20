package com.payroll.employee_payroll.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payroll.employee_payroll.entity.Payroll;
import com.payroll.employee_payroll.service.PayrollService;

@RestController
@RequestMapping("/payrolls")
public class PayrollController {

	@Autowired
	PayrollService ps;
	
	@PostMapping("/generate")
	public Payroll generate(@RequestBody Payroll payroll) {
		return ps.generatePayroll(payroll);
	}
	
	@GetMapping
	public List<Payroll> getAll() {
		return ps.getAllPayrolls();
	}
	
	@GetMapping("/{id}")
	public Payroll getbyId(@PathVariable Long id) {
		return ps.getPayrollById(id);
	}
}
