package com.kursaddcinar.controller;

import com.kursaddcinar.dto.DtoStudent;

public interface IStudentController {

	public DtoStudent findStudentById(Long id);
}
