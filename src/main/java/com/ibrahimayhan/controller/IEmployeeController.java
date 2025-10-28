package com.ibrahimayhan.controller;

import java.util.List;

import com.ibrahimayhan.dto.DtoEmployee;
import com.ibrahimayhan.entites.Employee;

public interface IEmployeeController {

	public List<DtoEmployee> findAllEmployees();
}
