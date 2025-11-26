package com.technoelevate.spring_boot_rest_api_crud_with_mysql.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequest {

	
	private int id;
	@NotEmpty(message = "Name must not be empty")
	private String name;
	@NotEmpty(message = "Email must not be empty")
	@Email(message = "pass email valid one")
	private String email;
	@NotEmpty(message = "Department must not be empty")
	private String department;
//	@Size(min = 21000, message = "Salary must be at least 21000")
//	@Size(max = 50000, message = "Salary must not exceed 50000")
	private double salary;
	@PastOrPresent(message = "Joining date must be in the past or present")
	private LocalDate joiningDate;
}
