package com.gvn.go_survey.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record RumahRequest(
        @NotBlank(message = "Bukti rumah wajib diisi") String buktiRumahAnswerCode,
        @NotBlank(message = "Kepemilikan rumah wajib diisi") String kepemilikanRumahAnswerCode,
        @Min(value = 0, message = "Lama tinggal tidak valid") int lamaTinggalTahun) {
}
