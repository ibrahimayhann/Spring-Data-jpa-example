package com.ibrahimayhan.Services.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibrahimayhan.Services.IAddressService;
import com.ibrahimayhan.dto.DtoAddress;
import com.ibrahimayhan.dto.DtoCustomer;
import com.ibrahimayhan.entites.Address;
import com.ibrahimayhan.entites.Customer;
import com.ibrahimayhan.repository.AddressRepository;

@Service
public class AddressServiceImpl implements IAddressService{
	
	@Autowired
	private AddressRepository addressRepository;
	
	

	@Override
	public DtoAddress getAddressById(Long id) {

		Optional<Address> optional =addressRepository.findById(id);
		if(optional.isEmpty())
			return null;
		else {
			DtoAddress dtoAddress=new DtoAddress();
			DtoCustomer dtoCustomer=new DtoCustomer();
			
			Address address= optional.get();
			Customer customer=optional.get().getCustomer();
			
			BeanUtils.copyProperties(address, dtoAddress);
			BeanUtils.copyProperties(customer,dtoCustomer);
			dtoAddress.setCustomer(dtoCustomer);
			return dtoAddress;
		}
		
	}

}
