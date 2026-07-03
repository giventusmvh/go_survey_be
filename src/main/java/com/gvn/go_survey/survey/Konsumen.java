package com.gvn.go_survey.survey;

import com.gvn.go_survey.master.MasterAnswer;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "konsumen")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Konsumen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "survey_id", nullable = false, unique = true)
    private Survey survey;

    @Column(nullable = false, length = 150)
    private String nama;

    @Column(nullable = false)
    private int umur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pekerjaan_answer_id", nullable = false)
    private MasterAnswer pekerjaanAnswer;

    @Column(length = 150)
    private String jabatan;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal penghasilan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lama_kerja_answer_id", nullable = false)
    private MasterAnswer lamaKerjaAnswer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bukti_pekerjaan_answer_id", nullable = false)
    private MasterAnswer buktiPekerjaanAnswer;

    @Column(name = "bukti_pekerjaan_foto_path", length = 255)
    private String buktiPekerjaanFotoPath;

    @Column(nullable = false, length = 500)
    private String alamat;

    @Column(name = "kondisi_rumah", length = 255)
    private String kondisiRumah;

    @Column(name = "has_usaha", nullable = false)
    private boolean hasUsaha;
}
