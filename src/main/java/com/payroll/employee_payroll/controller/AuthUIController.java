package com.payroll.employee_payroll.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.payroll.employee_payroll.entity.Employee;
import com.payroll.employee_payroll.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthUIController {
	
	@Autowired
	private EmployeeService es;
	
	@GetMapping("/")
	public String loginPage() {
		return "login";   
	}
	
	// Load register page
	@GetMapping("/register")
	public String registerPage() {
		return "register";
	}
	
	@PostMapping("/loginpage")
	public String loginPage(@RequestParam String email, @RequestParam String password,HttpSession session) {
		Employee e=es.loginEmployee(email, password);
		
		if(e==null) {
			session.setAttribute("msg", "Invalid Email or Password");
			return "redirect:/";
		}
		
		session.setAttribute("employee", e);
		return "redirect:/dashboard";
	}
	
	@PostMapping("/registerpage")
	public String registerPage(@ModelAttribute Employee employee,HttpSession session) {
		es.registerEmployee(employee);
		session.setAttribute("msg", "Registration successful! Please login.");
		return "redirect:/";
	}
  
	
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {
        if (session.getAttribute("employee") == null) {
            return "redirect:/";   // not logged in
        }
        return "dashboard";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

}
