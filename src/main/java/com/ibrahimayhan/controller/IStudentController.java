package com.ibrahimayhan.controller;

import java.util.List;

import com.ibrahimayhan.dto.DtoStudent;
import com.ibrahimayhan.dto.DtoStudentIU;
import com.ibrahimayhan.entites.Student;

public interface IStudentController {
	
	public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);//normalde bu metot parametre olarak Dto alır ama dto ilerde göreceğimiz için student alarak idare edeceğiz
	
	public List<DtoStudent> getAllStudents();
	
	public DtoStudent getStudentById(Integer id);
	
	public void deleteStudentById(Integer is);
	
	public DtoStudent updateStudent(Integer id,DtoStudentIU student);
}
