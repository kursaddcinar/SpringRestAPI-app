package com.kursaddcinar.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kursaddcinar.controller.IStudentController;
import com.kursaddcinar.dto.DtoStudent;
import com.kursaddcinar.service.Impl.StudentServiceImpl;

@RestController
@RequestMapping(path = "/rest/api/student")
public class StudentControllerImpl implements IStudentController{
	
	@Autowired
	public StudentServiceImpl studentService;
	
	@Override
	@GetMapping(path = "/list/{id}")
	public DtoStudent findStudentById(@PathVariable(required = true)	Long id) {
		return 	studentService.findStudentById(id);
	}

}
