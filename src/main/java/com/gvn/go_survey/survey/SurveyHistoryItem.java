package com.gvn.go_survey.survey;

import java.time.LocalDateTime;

public record SurveyHistoryItem(Long id, String namaKonsumen, String namaMarketing, LocalDateTime createdAt) {
}
