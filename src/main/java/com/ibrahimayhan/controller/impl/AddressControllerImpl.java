package com.ibrahimayhan.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibrahimayhan.Services.IAddressService;
import com.ibrahimayhan.controller.IAddressController;
import com.ibrahimayhan.dto.DtoAddress;

@RestController
@RequestMapping("rest/api/address")
public class AddressControllerImpl implements IAddressController{

	@Autowired
	private IAddressService addressService;
	
	@GetMapping("/list/{id}")
	@Override
	public DtoAddress getAddressById(@PathVariable(name = "id") Long id) {
		return addressService.getAddressById(id);
	}
	

}
