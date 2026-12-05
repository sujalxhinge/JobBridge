package com.sujal.jobridge.service;

import com.sujal.jobridge.dto.RegisterRequestDTO;
import com.sujal.jobridge.dto.RegisterResponseDTO;
import com.sujal.jobridge.dto.LoginRequestDTO;
import com.sujal.jobridge.dto.LoginResponseDTO;

public interface AuthService {

    RegisterResponseDTO register(RegisterRequestDTO request);
    LoginResponseDTO login(LoginRequestDTO request);
}