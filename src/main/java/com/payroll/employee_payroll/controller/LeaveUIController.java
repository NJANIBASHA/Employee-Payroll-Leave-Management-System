package com.payroll.employee_payroll.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.payroll.employee_payroll.entity.Employee;
import com.payroll.employee_payroll.entity.LeaveRequest;
import com.payroll.employee_payroll.service.LeaveRequestService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LeaveUIController {
	
	@Autowired
	private LeaveRequestService lrs;
	
	@GetMapping("/apply-leave")
	public String applyLeavePage(HttpSession session) {
		if(session.getAttribute("employee")==null) {
			return "redirect:/";
		}
		
		return "applyleave";	
	}
	
	@PostMapping("/applyleave")
	public String applyLeave(@RequestParam String startDate,
								@RequestParam String endDate,
								@RequestParam String reason, HttpSession session){
		Employee e=(Employee) session.getAttribute("employee");
		
		if(e==null) {
			return "redirect:/";
		}
		
		 
		LeaveRequest lr = new LeaveRequest();
		
		lr.setEmployee(e);
		lr.setStartDate(LocalDate.parse(startDate));
		lr.setEndDate(LocalDate.parse(endDate));
		lr.setReason(reason);
		lr.setStatus("PENDING");
		
		lrs.applyLeave(lr);
		
		return "redirect:/viewleaves";
	}
	 
    @GetMapping("/viewleaves")
    public String viewLeaves(HttpSession session, org.springframework.ui.Model model) {
        Employee e = (Employee) session.getAttribute("employee");
        if (e == null) return "redirect:/";

        List<LeaveRequest> leaves = lrs.getAllLeaves()
                .stream().filter(l -> l.getEmployee().getId().equals(e.getId())).toList();

        model.addAttribute("leaves", leaves);

        return "viewleaves";
    }

}
