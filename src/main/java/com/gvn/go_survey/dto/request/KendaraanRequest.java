package com.gvn.go_survey.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record KendaraanRequest(
        @NotNull(message = "Merk kendaraan wajib diisi") Long brandId,
        @NotNull(message = "Tipe kendaraan wajib diisi") Long typeId,
        @Min(value = 1980, message = "Tahun kendaraan tidak valid") int tahun,
        @NotBlank(message = "Warna kendaraan wajib diisi") String warna,
        @NotBlank(message = "Tujuan kredit wajib diisi") String tujuanKreditAnswerCode) {
}
