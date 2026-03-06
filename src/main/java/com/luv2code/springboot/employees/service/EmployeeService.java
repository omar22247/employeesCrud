package com.luv2code.springboot.employees.service;

import com.luv2code.springboot.employees.entity.Employee;
import com.luv2code.springboot.employees.request.EmployeeRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();
    Employee save(EmployeeRequest employeeRequest);
    Employee Update(Long id , EmployeeRequest employeeRequest);
    Employee findById(Long id);
    Employee convertToEmployee(Long id, EmployeeRequest employeeRequest);
    void deleteById(Long id);
}
