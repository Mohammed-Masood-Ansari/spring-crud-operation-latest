package com.technoelevate.spring_boot_rest_api_crud_with_mysql.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.technoelevate.spring_boot_rest_api_crud_with_mysql.dao.EmployeeDao;
import com.technoelevate.spring_boot_rest_api_crud_with_mysql.dto.EmployeeRequest;
import com.technoelevate.spring_boot_rest_api_crud_with_mysql.entity.Employee;
import com.technoelevate.spring_boot_rest_api_crud_with_mysql.exception.EmployeeNotFoundException;
import com.technoelevate.spring_boot_rest_api_crud_with_mysql.mapper.EmployeeMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee")
@Tag(name = "Employee Controller", description = "Controller for Employee CRUD operations")
public class EmployeeConntroller {

	@Autowired
	private EmployeeDao employeeDao;
	
	@GetMapping(value="/random")
	public int getRandomNumber() {
		return (int) (Math.random() * 100);
	}
	
	@GetMapping(value = "/addition/{a}/{b}")
	public double getAdditionOfTwoNumber(@PathVariable(name = "a") int a, @PathVariable(name = "b") int b) {
		return a+b;
	}
	
	@PostMapping(value = "/save-employee")
	@Operation(summary = "SAVE-EMPLOYEE", description = "API to save employee data")
	public ResponseEntity<Object> saveEmployeeController(@RequestBody @Valid 
			EmployeeRequest employeeRequest) {
        
		Employee employee=EmployeeMapper.convertToEmployee(employeeRequest);
		
		System.out.println("Employee saved: " + employee);
		Employee employee2=employeeDao.saveEmployeeDao(employee);
		
		if (employee2 != null) {
			return ResponseEntity.ok().body("Employee saved successfully with ID: " + employee2.getId());
		
		}else {
			return ResponseEntity.ok("something went wrong");
		}
		
	}
	
	@GetMapping(value="/getEmployee/{id}")
	public ResponseEntity<Map<String, Object>> getEmployeeById(@PathVariable(name = "id") int id) {
		
		Map<String, Object> map = new HashMap<String,Object>();
		
		Employee employee = employeeDao.getEmployeeByIdDao(id);
		if (employee != null) {
			map.put("employee-data = ", employee);
			return new ResponseEntity<Map<String,Object>>(map, HttpStatus.FOUND);
		} else {
			map.put("message = ", "given id employee not found");
			return new ResponseEntity<Map<String,Object>>(map, HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping(value="/getAllEmployee")
	public List<Employee> getAllEmployee() {
		return employeeDao.getAllEmployeeDao();
	}
	
	@PostMapping(value = "/saveMultipleEmployees")
	public List<Employee> saveMultipleEmployee(@RequestBody List<Employee> employees) {
		return employeeDao.saveMultipleEmployee(employees);
	}
	
	@GetMapping(value="/getEmployeeByEmail/{email}")
	public Employee getEmployeeByEmailDao(@PathVariable(name = "email") String email) {
		Employee employee=employeeDao.getEmployeeByEmailDao(email);
		
		if(employee==null) {
			throw new EmployeeNotFoundException("Employee with email "+email+" is not found");
		}
		
		return employee;
	}
	
	@GetMapping(value="/getEmployeeByName/{name}")
	public List<Employee> getEmployeeByNameController(@PathVariable(name = "name") String name)
	{
		return employeeDao.getEmployeeByNameDao(name);
	}
	
	@DeleteMapping(value="/deleteEmployeeByName/{name}")
	public boolean deleteEmployeeByNameController(@PathVariable(name = "name") String name) {
		return employeeDao.deleteEmployeeByNameDao(name);
	}
	
	@GetMapping(value="/getEmployeeWithPageNumbers/{pagenumber}")
	public Page<Employee> getEmployeeWithPageNumbersDao(@PathVariable(name = "pagenumber")
	int pagenumber){
		return employeeDao.getEmployeeWithPageNumbersDao(pagenumber);
	}
	
	@GetMapping(value="/sortEmployeeBySalaryAsc/{attributeName}")
	public List<Employee> sortEmployeeByAttributeDescController(@PathVariable(name = "attributeName") 
	String attributeName) {
		return employeeDao.sortEmployeeByAttributeDescDao(attributeName);
	}
	
	@GetMapping(value="/sortEmployeeBySalaryDesc/{attributeName}")
	public List<Employee> sortEmployeeByAttributeAscDao(@PathVariable(name = "attributeName") String attributeName) {
		return employeeDao.sortEmployeeByAttributeAscDao(attributeName);
	}
}
