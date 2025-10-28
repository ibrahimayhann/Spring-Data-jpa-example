package com.ibrahimayhan.Services;

import java.util.List;

import com.ibrahimayhan.dto.DtoStudent;
import com.ibrahimayhan.dto.DtoStudentIU;
import com.ibrahimayhan.entites.Student;

public interface IStudentService {
	
	public DtoStudent saveStudent(DtoStudentIU dtostudent);//veriyi kullanıcıdan alırken 3 lü aldım ama return ederken ikili döndüm
	
	public Student convertToEntity(DtoStudentIU dtoStudentIU);
	
	public DtoStudent convertToDto(Student student);
	
	public List<DtoStudent> getAllStudents();
	
	public DtoStudent getStudentById(Integer id);
	
	public void deleteStudentById(Integer id);
	
	public DtoStudent updateStudent(Integer id,DtoStudentIU student);


}
