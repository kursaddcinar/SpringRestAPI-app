package com.kursaddcinar.exception;

import lombok.Getter;

@Getter
public enum MessageType {
	
	NO_RECORD_EXIST		("1001","no record found."),
	GENERAL_EXPCEPTION	("9999","a general error occurred.");
	
	private String code;
	
	private String message;
	
	MessageType(String code,String message){
		this.code		=	code;
		this.message	=	message;
	}
}
