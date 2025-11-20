package com.payroll.employee_payroll.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.payroll.employee_payroll.entity.Employee;
import com.payroll.employee_payroll.entity.Payroll;
import com.payroll.employee_payroll.service.PayrollService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PayrollUIController {

    @Autowired
    private PayrollService payrollService;

    @GetMapping("/generate-payroll")
    public String generatePayrollPage(HttpSession session) {
        if (session.getAttribute("employee") == null) return "redirect:/";
        return "generatepayroll";
    }

    @PostMapping("/generatepayroll")
    public String generatePayroll(@RequestParam String month,
                                  @RequestParam double basicSalary,
                                  @RequestParam double hra,
                                  @RequestParam double allowances,
                                  @RequestParam double deductions,
                                  HttpSession session) {

        Employee e = (Employee) session.getAttribute("employee");
        if (e == null) return "redirect:/";

        Payroll p = new Payroll();
        p.setEmployee(e);
        p.setMonth(month);
        p.setBasicSalary(basicSalary);
        p.setHra(hra);
        p.setAllowances(allowances);
        p.setDeductions(deductions);
        p.setNetSalary(basicSalary + hra + allowances - deductions);
        p.setCreatedAt(LocalDate.now());

        payrollService.generatePayroll(p);

        return "redirect:/viewpayrolls";
    }

    @GetMapping("/viewpayrolls")
    public String viewPayrolls(HttpSession session, Model model) {
        Employee e = (Employee) session.getAttribute("employee");
        if (e == null) return "redirect:/";

        List<Payroll> payrolls = payrollService.getAllPayrolls()
                .stream().filter(p -> p.getEmployee().getId().equals(e.getId())).toList();

        model.addAttribute("payrolls", payrolls);

        return "viewpayrolls";
    }
}
