package com.kursaddcinar.service.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.kursaddcinar.dto.DtoCourse;
import com.kursaddcinar.dto.DtoStudent;
import com.kursaddcinar.dto.DtoTeacher;
import com.kursaddcinar.entity.Course;
import com.kursaddcinar.entity.Student;
import com.kursaddcinar.exception.BaseException;
import com.kursaddcinar.exception.ErrorMessage;
import com.kursaddcinar.exception.MessageType;
import com.kursaddcinar.repository.StudentRepository;
import com.kursaddcinar.service.IStudentService;

@Service
public class StudentServiceImpl implements IStudentService{
	
	@Autowired
	public StudentRepository studentRepository;
	
	@Override
	public DtoStudent findStudentById(Long id) {
		
		DtoStudent 	dtoStudent	=	new DtoStudent();
		DtoTeacher	dtoTeacher	=	new DtoTeacher();
		List<DtoCourse> dtoCourses	=	new ArrayList<>();
		
		
		Optional<Student>	optional	=	studentRepository.findById(id);
		if(optional	== null || optional.isEmpty()) {
//			will add exception 
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,id.toString()));
//			return null;
		}
		
		BeanUtils.copyProperties(optional.get(), dtoStudent);
		
		List<Course> courses = optional.get().getCourse();
		for (Course course : courses) {
			DtoCourse	dtoCourse	=	new DtoCourse();
			BeanUtils.copyProperties(course, dtoCourse);
			BeanUtils.copyProperties(course.getTeacher(), dtoTeacher);
			dtoCourse.setTeacher(dtoTeacher);
			
			dtoCourses.add(dtoCourse);
		}
		dtoStudent.setCourse(dtoCourses);
		
		
		return dtoStudent;
	}
	
}
