package com.gvn.go_survey.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record SurveyRequest(
        @Valid @NotNull(message = "Data konsumen wajib diisi") KonsumenRequest konsumen,
        @Valid @NotNull(message = "Data rumah wajib diisi") RumahRequest rumah,
        @Valid @NotNull(message = "Data kendaraan wajib diisi") KendaraanRequest kendaraan,
        @Valid UsahaRequest usaha) {
}
