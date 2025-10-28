package com.ibrahimayhan.Services;

import java.util.List;

import com.ibrahimayhan.dto.DtoEmployee;
import com.ibrahimayhan.entites.Employee;

public interface IEmployeeService {

	public List<DtoEmployee> findAllEmployees();
}
