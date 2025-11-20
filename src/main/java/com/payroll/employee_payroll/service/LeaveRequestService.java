package com.payroll.employee_payroll.service;

import java.util.List;

import com.payroll.employee_payroll.entity.LeaveRequest;


 
public interface LeaveRequestService {

    LeaveRequest applyLeave(LeaveRequest leave);

    List<LeaveRequest> getAllLeaves();

    LeaveRequest updateStatus(Long id, String status);
}
