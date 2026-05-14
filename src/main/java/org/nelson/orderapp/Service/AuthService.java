package org.nelson.orderapp.Service;


import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.data.model.User;
import org.nelson.orderapp.data.repository.UserRepository;
import org.nelson.orderapp.dto.request.LoginRequest;
import org.nelson.orderapp.dto.request.RegisterRequest;
import org.nelson.orderapp.dto.response.AuthResponse;
import org.nelson.orderapp.dto.response.UserResponse;
import org.nelson.orderapp.enums.UserRole;
import org.nelson.orderapp.mapper.UserMapper;
import org.nelson.orderapp.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserMapper userMapper;

    public UserResponse register(RegisterRequest request){
        if(userRepository.existByEmail(request.getUserEmail())){
            throw new RuntimeException("Email already exist");
        }
        if(userRepository.existByUsername(request.getUserName())){
            throw new RuntimeException("Username already exist");
        }
        User user = new User();
        user.setUserName(request.getUserName());
        user.setUserEmail(request.getUserEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setAddress(request.getAddress());
        user.setRole(UserRole.CUSTOMER);
        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new RuntimeException("invalid email or password"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("invalid password");
        }

        String token = jwtTokenProvider.generateToken(user);
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUserName(user.getUserName());
        response.setRole(user.getRole().name());
        return response;
    }
}
