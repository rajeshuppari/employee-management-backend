


package com.rajesh.employee_management.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rajesh.employee_management.dto.EmployeeDto;
import com.rajesh.employee_management.entity.Employee;
import com.rajesh.employee_management.exception.ResourceNotFoundException;
import com.rajesh.employee_management.mapper.EmployeeMapper;
import com.rajesh.employee_management.repository.EmployeeRepository;
import com.rajesh.employee_management.service.EmployeeService;


// tells springs this class contains the business logic  crate the auomatic object

@Service
public class EmployeeServiceImpl implements  EmployeeService {
	
	
	
	private EmployeeRepository employeeRepository;
	
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
	    this.employeeRepository = employeeRepository;
	}
	
	

	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		
		Employee employee =
	            EmployeeMapper.mapToEmployee(employeeDto);

	    Employee savedEmployee =
	            employeeRepository.save(employee);

	    return EmployeeMapper.mapToEmployeeDto(savedEmployee);
	}

	@Override
	// we need to handle exception for this
	public EmployeeDto getEmployeeById(Long employeeId) {
		
		Employee employee = employeeRepository.findById(employeeId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException(
	                            "Employee does not exist with id: " + employeeId));

	    return EmployeeMapper.mapToEmployeeDto(employee);
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {
	    List<Employee> employees = employeeRepository.findAll();

	    return employees.stream()
	            .map(EmployeeMapper::mapToEmployeeDto)
	            .toList();

	}

	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
		  Employee employee = employeeRepository.findById(employeeId)
		            .orElseThrow(() ->
		                    new ResourceNotFoundException(
		                            "Employee does not exist with id: " + employeeId));

		    employee.setFirstName(updatedEmployee.getFirstName());
		    employee.setLastName(updatedEmployee.getLastName());
		    employee.setEmail(updatedEmployee.getEmail());

		    Employee savedEmployee = employeeRepository.save(employee);

		    return EmployeeMapper.mapToEmployeeDto(savedEmployee);
		
		
		
	}

	@Override
	public void deleteEmployee(Long employeeId) {
		
		
		 Employee employee = employeeRepository.findById(employeeId)
		            .orElseThrow(() ->
		                    new ResourceNotFoundException(
		                            "Employee does not exist with id: " + employeeId));

		    employeeRepository.delete(employee);
		    // for delete also we need to pass object
		
	}
	
}
