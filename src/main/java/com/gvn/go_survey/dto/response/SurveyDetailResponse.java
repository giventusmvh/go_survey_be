package com.gvn.go_survey.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SurveyDetailResponse(
        SurveyInfo survey,
        KonsumenDetail konsumen,
        RumahDetail rumah,
        KendaraanDetail kendaraan,
        UsahaDetail usaha) {

    public record SurveyInfo(Long id, boolean status, LocalDateTime createdAt) {
    }

    public record KonsumenDetail(
            String nama,
            int umur,
            CodedAnswer pekerjaan,
            String jabatan,
            BigDecimal penghasilan,
            CodedAnswer lamaKerja,
            CodedAnswerWithFoto buktiPekerjaan,
            String alamat,
            String kondisiRumah,
            boolean hasUsaha) {
    }

    public record RumahDetail(
            CodedAnswerWithFoto buktiRumah,
            CodedAnswer kepemilikanRumah,
            int lamaTinggalTahun) {
    }

    public record KendaraanDetail(
            String merk,
            String tipe,
            int tahun,
            String warna,
            CodedAnswer tujuanKredit) {
    }

    public record UsahaDetail(
            String namaUsaha,
            CodedAnswer kepemilikanTempatUsaha,
            CodedAnswer lamaUsaha,
            BigDecimal omzet,
            String fotoUsahaUrl) {
    }
}
