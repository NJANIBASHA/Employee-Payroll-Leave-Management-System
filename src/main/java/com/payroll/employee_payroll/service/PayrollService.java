package com.payroll.employee_payroll.service;

import java.util.List;

import com.payroll.employee_payroll.entity.Payroll;

public interface PayrollService {

    Payroll generatePayroll(Payroll payroll);

    List<Payroll> getAllPayrolls();

    Payroll getPayrollById(Long id);
}
