package com.gvn.go_survey.master;

import java.time.LocalDateTime;

public record QuestionAnswerView(
        Long id,
        String codeQuestion,
        String codeAnswerId,
        String codeAnswerValue,
        boolean status,
        LocalDateTime createdAt) {
}
