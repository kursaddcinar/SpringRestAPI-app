package com.kursaddcinar.service;


import com.kursaddcinar.jwt.AuthResponse;
import com.kursaddcinar.jwt.RefreshTokenRequest;

public interface IRefreshTokenService {

	public AuthResponse refreshToken(RefreshTokenRequest request);
}
