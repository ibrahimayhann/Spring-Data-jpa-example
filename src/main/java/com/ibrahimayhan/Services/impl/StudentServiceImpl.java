package com.ibrahimayhan.Services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibrahimayhan.Services.IStudentService;
import com.ibrahimayhan.dto.DtoCourse;
import com.ibrahimayhan.dto.DtoStudent;
import com.ibrahimayhan.dto.DtoStudentIU;
import com.ibrahimayhan.entites.Course;
import com.ibrahimayhan.entites.Student;
import com.ibrahimayhan.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentServiceImpl implements IStudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public DtoStudent saveStudent(DtoStudentIU dtostudentIU) {//save metodunu daha basitleştirmek için 2 tane convert metodu yazdım onları burada çağırıp kullandım
		Student student=convertToEntity(dtostudentIU);		  //yazdığım metotlar alttaki converttodto ve converttoentity
		
		Student dbStudent= studentRepository.save(student);
		
		return convertToDto(dbStudent);
	}

	@Override
	public Student convertToEntity(DtoStudentIU dtoStudentIU) {
		Student student = new Student();
	    BeanUtils.copyProperties(dtoStudentIU, student);
	    return student;
	}


	@Override
	public DtoStudent convertToDto(Student student) {
		DtoStudent dto=new DtoStudent();
		BeanUtils.copyProperties(student, dto);
		return dto;
	}
	
	
	
	
	@Override
	public List<DtoStudent> getAllStudents() {
		
		List<DtoStudent> dtoList=new ArrayList<>();

		List<Student> studentList= studentRepository.findAll();
		for (Student student : studentList) {
			DtoStudent dto=convertToDto(student);
			dtoList.add(dto);
		}
		return dtoList;
	}

	@Override
	public DtoStudent getStudentById(Integer id) {
		/*Optional<Student> optional= studentRepository.findById(id);
		if(optional.isPresent())
			return convertToDto(optional.get()) ;
		
		return null;*/
		
		Optional<Student> optional= studentRepository.findById(id);
		if(optional.isEmpty())
			return null;
		else {
			
			DtoStudent dtoStudent=new DtoStudent();
			
			
			Student dbStudent=optional.get();
			BeanUtils.copyProperties(dbStudent, dtoStudent);
			
			for (Course course  : dbStudent.getCourses()) {
				DtoCourse dtoCourse=new DtoCourse();
				BeanUtils.copyProperties(course, dtoCourse);
				
				dtoStudent.getCourses().add(dtoCourse);
			}
			return dtoStudent;
		}
			
		
		
	}

	@Override
	public void deleteStudentById(Integer id) {
		
		studentRepository.deleteById(id);
	}

	@Override
	public DtoStudent updateStudent(Integer id, DtoStudentIU student) {
		
		Optional<Student> optional= studentRepository.findById(id);
		if(optional.isPresent())
		{
			Student studentfromoptional= optional.get() ;
			BeanUtils.copyProperties(student, studentfromoptional);
			
			Student returnStudent= studentRepository.save(studentfromoptional);
			
			return convertToDto(returnStudent);
		}
			
		
		throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student with ID " + id + " not found");
		
	}




}
