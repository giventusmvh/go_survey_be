package com.gvn.go_survey.dto.response;

import java.time.LocalDateTime;

public record SurveyHistoryItem(Long id, String namaKonsumen, String namaMarketing, LocalDateTime createdAt) {
}
