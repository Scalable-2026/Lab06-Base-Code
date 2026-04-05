package com.scalable.lab06.service;

import com.scalable.lab06.dto.AuthResponse;
import com.scalable.lab06.dto.LoginRequest;
import com.scalable.lab06.dto.RegisterRequest;
import com.scalable.lab06.model.User;
import com.scalable.lab06.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // TODO: Implement register(RegisterRequest request)
    // 1. Check if email already exists using userRepository.existsByEmail()
    //    - If yes, throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists")
    // 2. Create a new User with name, email, hashed password (passwordEncoder.encode()), and default role
    // 3. Save the user to the database
    // 4. Generate a JWT token using jwtService.generateToken(user)
    // 5. Return new AuthResponse(token, 3600000)

    // TODO: Implement login(LoginRequest request)
    // 1. Find user by email using userRepository.findByEmail()
    //    - If not found, throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials")
    // 2. Verify password using passwordEncoder.matches(request.password(), user.getPassword())
    //    - If mismatch, throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials")
    // 3. Generate a JWT token using jwtService.generateToken(user)
    // 4. Return new AuthResponse(token, 3600000)
}
