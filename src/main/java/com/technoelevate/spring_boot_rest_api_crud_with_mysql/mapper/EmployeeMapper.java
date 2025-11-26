package com.technoelevate.spring_boot_rest_api_crud_with_mysql.mapper;

import com.technoelevate.spring_boot_rest_api_crud_with_mysql.dto.EmployeeRequest;
import com.technoelevate.spring_boot_rest_api_crud_with_mysql.entity.Employee;

public class EmployeeMapper {

	/**
	 * Convert EmployeeRequest DTO to Employee entity
	 * @param employeeRequest
	 * @return Employee
	 */
	public  static Employee convertToEmployee(EmployeeRequest employeeRequest) {
		
		Employee employee = new Employee();
		
		employee.setId(employeeRequest.getId());
		employee.setName(employeeRequest.getName());
		employee.setEmail(employeeRequest.getEmail());
		employee.setDepartment(employeeRequest.getDepartment());
		employee.setSalary(employeeRequest.getSalary());
		employee.setJoiningDate(employeeRequest.getJoiningDate());
		
		return employee;
	}
	
	/**
	 * Convert Employee entity to EmployeeRequest DTO
	 * @param employee
	 * @return EmployeeRequest
	 */
	
	public static EmployeeRequest convertToEmployeeRequest(Employee employee) {
		
		EmployeeRequest employeeRequest = new EmployeeRequest();
		
		employeeRequest.setId(employee.getId());
		employeeRequest.setName(employee.getName());
		employeeRequest.setEmail(employee.getEmail());
		employeeRequest.setDepartment(employee.getDepartment());
		employeeRequest.setSalary(employee.getSalary());
		employeeRequest.setJoiningDate(employee.getJoiningDate());
		
		return employeeRequest;
		
	}
}
