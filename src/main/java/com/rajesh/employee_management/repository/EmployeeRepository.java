package com.rajesh.employee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rajesh.employee_management.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
	
	
	/**save()
	findById()
	findAll()
	deleteById()
	count()
	existsById()**/
	
	// spring data jpa provide all the crud methods  from jparepositry  No implementation required.

}
