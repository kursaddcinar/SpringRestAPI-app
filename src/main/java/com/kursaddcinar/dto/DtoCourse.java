package com.kursaddcinar.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoCourse {

	private Long id;
	
	private String title;
	
	private String description;
	
	private DtoTeacher teacher;
}
