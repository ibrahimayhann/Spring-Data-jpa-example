package com.ibrahimayhan.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibrahimayhan.Services.ICustomerService;
import com.ibrahimayhan.controller.ICustomerController;
import com.ibrahimayhan.dto.DtoCustomer;


@RestController
@RequestMapping("rest/api/customer")
public class CustomerControllerImpl implements ICustomerController{
	
	
	@Autowired
	private ICustomerService CustomerService;
	
	

	
	@GetMapping(path = "/list/{id}")
	@Override
	public DtoCustomer getCustomerById(@PathVariable(name="id") Long id) {

		return CustomerService.getCustomerById(id);
	}

}
