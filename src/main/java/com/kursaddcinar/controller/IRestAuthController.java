package com.kursaddcinar.controller;

import com.kursaddcinar.dto.DtoUser;
import com.kursaddcinar.jwt.AuthRequest;
import com.kursaddcinar.jwt.AuthResponse;
import com.kursaddcinar.jwt.RefreshTokenRequest;

public interface IRestAuthController {

	public DtoUser register(AuthRequest request);
	
	public AuthResponse authenticate(AuthRequest request);
	
	public AuthResponse refreshToken(RefreshTokenRequest request);
}
