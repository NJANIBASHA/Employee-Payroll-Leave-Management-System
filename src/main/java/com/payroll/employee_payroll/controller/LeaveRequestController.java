package com.payroll.employee_payroll.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.payroll.employee_payroll.entity.LeaveRequest;
import com.payroll.employee_payroll.service.LeaveRequestService;

@RestController
@RequestMapping("/leaves")
public class LeaveRequestController {
	
	@Autowired
	LeaveRequestService lrs;
	
	@PostMapping("/apply")
	public LeaveRequest apply(@RequestBody LeaveRequest leave) {
		leave.setStatus("PENDING");
		return lrs.applyLeave(leave);
	}
	
	@GetMapping
	public List<LeaveRequest> getAllLeaves(){
		return lrs.getAllLeaves();
	}
	
	@PutMapping("/{id}")
	public LeaveRequest updateStatus(@PathVariable Long id, @RequestParam String status) {
		return lrs.updateStatus(id, status);
	}

}
