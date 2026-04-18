package com.swathi.auth.service;

import com.swathi.auth.dto.AuthResponse;
import com.swathi.auth.dto.LoginRequest;
import com.swathi.auth.dto.RegisterRequest;
import com.swathi.auth.model.User;
import com.swathi.auth.repository.UserRepository;
import com.swathi.auth.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthService(AuthenticationManager authenticationManager, UserRepository userRepository,
                       PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        String accessToken = tokenProvider.generateToken(authentication);
        String refreshToken = tokenProvider.generateRefreshToken(request.username());
        return new AuthResponse(accessToken, refreshToken, request.username());
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new RuntimeException("Username already exists");
        }
        User user = new User(request.username(), passwordEncoder.encode(request.password()), request.email());
        user.setRoles(Set.of("ROLE_USER"));
        userRepository.save(user);
        return login(new LoginRequest(request.username(), request.password()));
    }

    public AuthResponse refreshToken(String bearerToken) {
        String token = bearerToken.replace("Bearer ", "");
        if (!tokenProvider.validateToken(token)) {
            throw new RuntimeException("Invalid refresh token");
        }
        String username = tokenProvider.getUsernameFromToken(token);
        String accessToken = tokenProvider.generateRefreshToken(username);
        String refreshToken = tokenProvider.generateRefreshToken(username);
        return new AuthResponse(accessToken, refreshToken, username);
    }
}
