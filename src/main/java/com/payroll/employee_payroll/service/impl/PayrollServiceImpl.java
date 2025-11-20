package com.payroll.employee_payroll.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payroll.employee_payroll.entity.Payroll;
import com.payroll.employee_payroll.repository.PayrollRepository;
import com.payroll.employee_payroll.service.PayrollService;

@Service
public class PayrollServiceImpl implements PayrollService {

    @Autowired
    private PayrollRepository payrollRepository;

    @Override
    public Payroll generatePayroll(Payroll payroll) {
        return payrollRepository.save(payroll);
    }

    @Override
    public List<Payroll> getAllPayrolls() {
        List<Payroll> list = new ArrayList<>();
        payrollRepository.findAll().forEach(list::add);
        return list;
    }

    @Override
    public Payroll getPayrollById(Long id) {
        return payrollRepository.findById(id).orElse(null);
    }
}
