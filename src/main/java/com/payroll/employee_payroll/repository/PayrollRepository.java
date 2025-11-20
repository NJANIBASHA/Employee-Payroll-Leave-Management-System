package com.payroll.employee_payroll.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.payroll.employee_payroll.entity.Payroll;
@Repository
public interface PayrollRepository extends CrudRepository<Payroll, Long> {

}
