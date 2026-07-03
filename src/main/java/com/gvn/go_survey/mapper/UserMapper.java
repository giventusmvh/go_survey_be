package com.gvn.go_survey.mapper;

import com.gvn.go_survey.dto.response.RegisterResponse;
import com.gvn.go_survey.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper implements EntityMapper<User, RegisterResponse> {

    @Override
    public RegisterResponse toDto(User entity) {
        return new RegisterResponse(entity.getId(), entity.getUsername(), entity.getNama(), entity.getRole().name());
    }
}
