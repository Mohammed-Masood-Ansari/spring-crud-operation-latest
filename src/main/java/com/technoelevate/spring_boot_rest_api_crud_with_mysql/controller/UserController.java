package com.technoelevate.spring_boot_rest_api_crud_with_mysql.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

	@GetMapping("/getUser")
	public String getUser() {
		return "Hello User";
	}
}
