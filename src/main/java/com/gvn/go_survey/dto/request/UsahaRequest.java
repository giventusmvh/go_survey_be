package com.gvn.go_survey.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record UsahaRequest(
        @NotBlank(message = "Nama usaha wajib diisi") String namaUsaha,
        @NotBlank(message = "Kepemilikan tempat usaha wajib diisi") String kepemilikanTempatUsahaAnswerCode,
        @NotBlank(message = "Lama usaha wajib diisi") String lamaUsahaAnswerCode,
        @NotNull(message = "Omzet wajib diisi") @Positive(message = "Omzet harus lebih dari 0") BigDecimal omzet) {
}
