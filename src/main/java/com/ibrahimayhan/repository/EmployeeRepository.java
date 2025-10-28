package com.ibrahimayhan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibrahimayhan.entites.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
