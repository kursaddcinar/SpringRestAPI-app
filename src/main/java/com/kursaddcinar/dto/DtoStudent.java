package com.kursaddcinar.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoStudent {

	private Long id;

	private String name;

	private String email;
	
	private List<DtoCourse> course;
}
