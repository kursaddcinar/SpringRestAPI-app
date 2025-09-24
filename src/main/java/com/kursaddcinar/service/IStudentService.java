package com.kursaddcinar.service;

import com.kursaddcinar.dto.DtoStudent;

public interface IStudentService {
	
	public DtoStudent findStudentById(Long id);
}
