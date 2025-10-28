package com.ibrahimayhan.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibrahimayhan.Services.IEmployeeService;
import com.ibrahimayhan.controller.IEmployeeController;
import com.ibrahimayhan.dto.DtoEmployee;

@RestController
@RequestMapping("/rest/api/employee")
public class EmployeeControllerImpl implements IEmployeeController {

	@Autowired
	private IEmployeeService employeeService;
	
	
	@GetMapping("/list")
	@Override
	public List<DtoEmployee> findAllEmployees() {

		return employeeService.findAllEmployees();
	}

	
}
