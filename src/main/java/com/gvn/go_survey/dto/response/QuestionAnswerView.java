package com.gvn.go_survey.dto.response;

import java.time.LocalDateTime;

public record QuestionAnswerView(
        Long id,
        String codeQuestion,
        String codeAnswerId,
        String codeAnswerValue,
        boolean status,
        LocalDateTime createdAt) {
}
