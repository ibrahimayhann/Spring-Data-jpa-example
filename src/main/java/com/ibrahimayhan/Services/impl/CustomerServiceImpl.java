package com.ibrahimayhan.Services.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibrahimayhan.Services.ICustomerService;
import com.ibrahimayhan.dto.DtoAddress;
import com.ibrahimayhan.dto.DtoCustomer;
import com.ibrahimayhan.entites.Address;
import com.ibrahimayhan.entites.Customer;
import com.ibrahimayhan.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements ICustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	

	@Override
	public DtoCustomer getCustomerById(Long id) {
		
		DtoCustomer dtoCustomer=new DtoCustomer();
		DtoAddress dtoAddress=new DtoAddress();
		
		Optional<Customer> optional =  customerRepository.findById(id);
		
		if(optional.isEmpty()) {
			return null;
		}
		Customer customer=optional.get();
		Address address=optional.get().getAddress();
		
		BeanUtils.copyProperties(customer, dtoCustomer);
		BeanUtils.copyProperties(address, dtoAddress);//
		
		dtoCustomer.setAddress(dtoAddress);
		return dtoCustomer;
	}
	

}
