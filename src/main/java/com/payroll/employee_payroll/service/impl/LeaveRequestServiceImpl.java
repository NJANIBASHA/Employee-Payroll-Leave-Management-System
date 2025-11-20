package com.payroll.employee_payroll.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payroll.employee_payroll.entity.LeaveRequest;
import com.payroll.employee_payroll.repository.LeaveRequestRepository;
import com.payroll.employee_payroll.service.LeaveRequestService;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService{

	@Autowired
	LeaveRequestRepository lrr;
	
	@Override
	public LeaveRequest applyLeave(LeaveRequest leave) {
		
		return lrr.save(leave);
	}

	@Override
	public List<LeaveRequest> getAllLeaves() {
		
		List<LeaveRequest> list=new ArrayList<>();
		
		lrr.findAll().forEach(list::add);
		return list;
	}

	@Override
	public LeaveRequest updateStatus(Long id, String status) {
		LeaveRequest leave= lrr.findById(id).orElse(null);
		if (leave != null) {
            leave.setStatus(status);
            return lrr.save(leave);
        }
        return null;
	}

}
