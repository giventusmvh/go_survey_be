package com.gvn.go_survey.service.impl;

import com.gvn.go_survey.dto.request.LoginRequest;
import com.gvn.go_survey.dto.request.RegisterRequest;
import com.gvn.go_survey.dto.response.LoginResponse;
import com.gvn.go_survey.dto.response.RegisterResponse;
import com.gvn.go_survey.entity.Role;
import com.gvn.go_survey.entity.User;
import com.gvn.go_survey.exception.BadRequestException;
import com.gvn.go_survey.exception.UnauthorizedException;
import com.gvn.go_survey.mapper.UserMapper;
import com.gvn.go_survey.repository.UserRepository;
import com.gvn.go_survey.security.JwtService;
import com.gvn.go_survey.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserMapper userMapper;

    @Override
    public LoginResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        } catch (BadCredentialsException | DisabledException ex) {
            throw new UnauthorizedException("Username atau password salah.");
        }

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new UnauthorizedException("Username atau password salah."));

        String token = jwtService.generateToken(user.getId(), user.getUsername(), user.getRole().name());
        return new LoginResponse(token, user.getNama(), user.getRole().name());
    }

    @Override
    @Transactional
    public RegisterResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new BadRequestException("Username sudah digunakan.");
        }

        User user = User.builder()
                .username(request.username())
                .passwordHash(passwordEncoder.encode(request.password()))
                .nama(request.nama())
                .role(Role.MARKETING)
                .active(true)
                .build();

        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }
}
