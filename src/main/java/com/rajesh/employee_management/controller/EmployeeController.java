package com.rajesh.employee_management.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rajesh.employee_management.dto.EmployeeDto;
import com.rajesh.employee_management.service.EmployeeService;


@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")

public class EmployeeController {
	
	private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    } 
    // responsible for object creation
    
    // git is done  
    // hhhshshhhshhshshshhshshsh

    // Create Employee REST API
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(
            @RequestBody EmployeeDto employeeDto) {

        EmployeeDto savedEmployee =
                employeeService.createEmployee(employeeDto);

        return new ResponseEntity<>(
                savedEmployee,
                HttpStatus.CREATED);
    }
    
    
    

    // Get Employee By Id REST API
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(
            @PathVariable("id") Long employeeId) {

        EmployeeDto employeeDto =
                employeeService.getEmployeeById(employeeId);

        return ResponseEntity.ok(employeeDto);
    }

    // Get All Employees REST API
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {

        List<EmployeeDto> employees =
                employeeService.getAllEmployees();

        return ResponseEntity.ok(employees);
    }

    // Update Employee REST API
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable("id") Long employeeId,
            @RequestBody EmployeeDto updatedEmployee) {

        EmployeeDto employeeDto =
                employeeService.updateEmployee(
                        employeeId,
                        updatedEmployee);

        return ResponseEntity.ok(employeeDto);
    }

    // Delete Employee REST API
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable("id") Long employeeId) {

        employeeService.deleteEmployee(employeeId);

        return ResponseEntity.ok(
                "Employee deleted successfully");
    }
    
    
    
    
	
}
