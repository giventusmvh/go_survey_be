package com.gvn.go_survey.service;

import com.gvn.go_survey.dto.request.LoginRequest;
import com.gvn.go_survey.dto.request.RegisterRequest;
import com.gvn.go_survey.dto.response.LoginResponse;
import com.gvn.go_survey.dto.response.RegisterResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    RegisterResponse register(RegisterRequest request);
}
