package com.kursaddcinar.service;

import com.kursaddcinar.dto.DtoUser;
import com.kursaddcinar.jwt.AuthRequest;
import com.kursaddcinar.jwt.AuthResponse;

public interface IAuthService {

	public DtoUser register(AuthRequest request);
	
	public AuthResponse authenticate(AuthRequest request);
}
