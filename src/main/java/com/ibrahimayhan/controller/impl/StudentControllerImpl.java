package com.ibrahimayhan.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibrahimayhan.Services.IStudentService;
import com.ibrahimayhan.controller.IStudentController;
import com.ibrahimayhan.dto.DtoStudent;
import com.ibrahimayhan.dto.DtoStudentIU;
import com.ibrahimayhan.entites.Student;

import jakarta.validation.Valid;

@RestController
@RequestMapping("rest/api/student")
public class StudentControllerImpl implements IStudentController {

	@Autowired
	private IStudentService studentService;
	//private StudentServiceImpl studentServiceImpl; normalde böyle yapardık ama yukarıdaki daha doğrudur
	
	@PostMapping(path = "/save")
	@Override //alttaki save student metoduna @valid anotasyonu ekledim eğer bunu eklemeseydim entity clasındaki notempty anatosyanları geçersiz olurdu. bunu ekledim ki aktif olsun 
	public DtoStudent saveStudent(@RequestBody @Valid DtoStudentIU dtoStudentIU) {
		return studentService.saveStudent(dtoStudentIU);
	}

	@GetMapping(path = "/list")
	@Override
	public List<DtoStudent> getAllStudents() {
		return studentService.getAllStudents();
	}

	@GetMapping(path = "/list/{id}")
	@Override
	public DtoStudent getStudentById(@PathVariable(name = "id") Integer id) {
		return studentService.getStudentById(id);
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public void deleteStudentById(@PathVariable(name = "id") Integer id) {
		studentService.deleteStudentById(id);
		
	}

	@PutMapping(path = "/update/{id}")
	@Override
	public DtoStudent updateStudent(@PathVariable(name = "id") Integer id,@RequestBody DtoStudentIU student) {

		return studentService.updateStudent(id, student);
	}

}
