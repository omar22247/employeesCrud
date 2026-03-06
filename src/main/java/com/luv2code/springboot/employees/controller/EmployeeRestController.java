package com.luv2code.springboot.employees.controller;

import com.luv2code.springboot.employees.dao.EmployeeDAO;
import com.luv2code.springboot.employees.entity.Employee;
import com.luv2code.springboot.employees.request.EmployeeRequest;
import com.luv2code.springboot.employees.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(
        name = "Employee Rest API Endpoints",
        description = "Operations related to employees"
)

public class EmployeeRestController {
    private EmployeeService employeeService;
    @Autowired
    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Operation(
            summary = "Get all employees",
            description = "Retrieve a list of all employees"
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Employee> findAll() {
        return employeeService.findAll();
    }


    @GetMapping("/{employeeId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(
            summary = "Fetch single employee",
            description = "Get a single employee from database"
    )
    public Employee getEmployee(
            @PathVariable
            @Min(1) Long employeeId) {

        Employee employee = employeeService.findById(employeeId);

        return employee;
    }

    @Operation(
            summary = "Add an employee",
            description = "Retrieve a list of all employees"
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee addEmployee(
            @Valid @RequestBody EmployeeRequest employeeRequest) {

        return employeeService.save(employeeRequest);
    }

    @Operation(
            summary = "Update an employee",
            description = "Update the details of current employee"
    )
    @PutMapping("/{employeeId}")
    @ResponseStatus(HttpStatus.OK)
    public Employee updateEmployee(
            @PathVariable @Min(1) Long employeeId,
            @Valid @RequestBody EmployeeRequest employeeRequest) {

        Employee dbEmployee = employeeService.Update(employeeId, employeeRequest);
        return dbEmployee;
    }

    @Operation(
            summary = "Delete an employee",
            description = "Remove an employee from the database"
    )
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<String> deleteEmployee(@PathVariable @Min(1) Long employeeId) {

        employeeService.deleteById(employeeId);

        return ResponseEntity.ok("Employee deleted successfully");
    }


}
