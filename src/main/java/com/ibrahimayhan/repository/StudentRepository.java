package com.ibrahimayhan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibrahimayhan.entites.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
