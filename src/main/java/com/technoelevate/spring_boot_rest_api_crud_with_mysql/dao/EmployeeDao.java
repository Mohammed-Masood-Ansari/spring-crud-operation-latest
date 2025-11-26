package com.technoelevate.spring_boot_rest_api_crud_with_mysql.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.technoelevate.spring_boot_rest_api_crud_with_mysql.entity.Employee;
import com.technoelevate.spring_boot_rest_api_crud_with_mysql.repository.EmployeeRepository;

@Repository
public class EmployeeDao {

	@Autowired
	private EmployeeRepository repository;

	public Employee saveEmployeeDao(Employee employee) {
		return repository.saveAndFlush(employee);
	}

	public Employee getEmployeeByIdDao(int id) {

		Optional<Employee> optional = repository.findById(id);

		if (optional.isPresent()) {
			return optional.get();
		}
		return null;
	}

	public List<Employee> getAllEmployeeDao() {
		return repository.findAll();
	}

	public List<Employee> saveMultipleEmployee(List<Employee> employees) {
		return repository.saveAll(employees);
	}

	public Employee getEmployeeByEmailDao(String email) {

		return repository.findByEmail(email);
	}
	
	public List<Employee> getEmployeeByNameDao(String name)
	{
        return repository.getEmployeeByName(name);
	}
	
	public boolean deleteEmployeeByNameDao(String name) {
		
		List<Employee> employees=getEmployeeByNameDao(name);
		
		if(employees.isEmpty()) {
			return false;
		}
		
		repository.deleteEmployeeByName(name);
		
		return true;
	}
	
	public Page<Employee> getEmployeeWithPageNumbersDao(int pagenumber){
		
		return repository.findAll(PageRequest.of(pagenumber, 2));
		
	}
	
	public List<Employee> sortEmployeeByAttributeDescDao(String attributeName) {
		return repository.findAll(Sort.by(Order.asc(attributeName)));
	}
	
	public List<Employee> sortEmployeeByAttributeAscDao(String attributeName) {
		return repository.findAll(Sort.by(Order.desc(attributeName)));
	}
}
