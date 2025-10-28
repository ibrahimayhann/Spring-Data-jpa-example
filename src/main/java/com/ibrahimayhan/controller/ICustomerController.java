package com.ibrahimayhan.controller;

import com.ibrahimayhan.dto.DtoCustomer;

public interface ICustomerController {
	
	public DtoCustomer getCustomerById(Long id);

}
