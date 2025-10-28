package com.ibrahimayhan.Services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibrahimayhan.Services.IEmployeeService;
import com.ibrahimayhan.dto.DtoDepartment;
import com.ibrahimayhan.dto.DtoEmployee;
import com.ibrahimayhan.entites.Employee;
import com.ibrahimayhan.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements IEmployeeService{

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public List<DtoEmployee> findAllEmployees() {
		
		List<DtoEmployee> dtoEmployeeList=new ArrayList<>();

		List<Employee> employeeList=employeeRepository.findAll();
		
		if(employeeList!=null&&!employeeList.isEmpty()) {
			
			for (Employee employee : employeeList) {
				
				DtoEmployee dtoEmployee=new DtoEmployee();
				DtoDepartment dtoDepartment=new DtoDepartment();
				
				BeanUtils.copyProperties(employee, dtoEmployee);
				BeanUtils.copyProperties(employee.getDepartment(), dtoDepartment);
				
				dtoEmployee.setDepartment(dtoDepartment);
				
				dtoEmployeeList.add(dtoEmployee);
				
				//Bu alttaki kod daha karmaşık ve daha kısadır dto department nesnesini ayrı bir satırda oluşturarak değil de  constructor ile new leyip fieldlerini setdepartment metodu içinde constructor ile oluşturmaktır
				//dtoEmployee.setDepartment(new DtoDepartment(employee.getDepartment().getId(),employee.getDepartment().getDepartmentName()));
				
			}
			
		}
		
		
		return dtoEmployeeList;
	}

}
