
package com.sujal.jobridge.service.impl;

import com.sujal.jobridge.dto.RegisterRequestDTO;
import com.sujal.jobridge.dto.RegisterResponseDTO;
import com.sujal.jobridge.entity.Role;
import com.sujal.jobridge.entity.User;
import com.sujal.jobridge.repository.UserRepository;
import com.sujal.jobridge.service.AuthService;
import com.sujal.jobridge.dto.LoginRequestDTO;
import com.sujal.jobridge.dto.LoginResponseDTO;

import com.sujal.jobridge.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.sujal.jobridge.exception.DuplicateResourceException;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    public RegisterResponseDTO register(RegisterRequestDTO request) {

        // 1. Check whether email already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already registered");
        }

        // 2. Encrypt password
        String encodedPassword =
                passwordEncoder.encode(request.getPassword());

        // 3. Create candidate user
        User user = new User(
                request.getName(),
                request.getEmail(),
                encodedPassword,
                Role.CANDIDATE
        );

        // 4. Save user
        User savedUser = userRepository.save(user);

        // 5. Prepare response DTO
        RegisterResponseDTO response = new RegisterResponseDTO();

        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole().name());

        return response;

    }
    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {

        // 1. Authenticate user credentials
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // 2. Find authenticated user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 3. Generate JWT token
        String token = jwtService.generateToken(user.getEmail());

        // 4. Prepare login response
        LoginResponseDTO response = new LoginResponseDTO();

        response.setToken(token);
        response.setTokenType("Bearer");
        response.setUserId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());

        return response;
    }

}
