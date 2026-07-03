package com.gvn.go_survey.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record KonsumenRequest(
        @NotBlank(message = "Nama wajib diisi") String nama,
        @Min(value = 17, message = "Umur minimal 17 tahun") int umur,
        @NotBlank(message = "Pekerjaan wajib diisi") String pekerjaanAnswerCode,
        String jabatan,
        @NotNull(message = "Penghasilan wajib diisi") @Positive(message = "Penghasilan harus lebih dari 0") BigDecimal penghasilan,
        @NotBlank(message = "Lama kerja wajib diisi") String lamaKerjaAnswerCode,
        @NotBlank(message = "Bukti pekerjaan wajib diisi") String buktiPekerjaanAnswerCode,
        @NotBlank(message = "Alamat wajib diisi") String alamat,
        String kondisiRumah,
        boolean hasUsaha) {
}
