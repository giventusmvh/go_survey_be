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
@Table(name = "data_usaha")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataUsaha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "survey_id", nullable = false, unique = true)
    private Survey survey;

    @Column(name = "nama_usaha", nullable = false, length = 150)
    private String namaUsaha;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kepemilikan_tempat_usaha_answer_id", nullable = false)
    private MasterAnswer kepemilikanTempatUsahaAnswer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lama_usaha_answer_id", nullable = false)
    private MasterAnswer lamaUsahaAnswer;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal omzet;

    @Column(name = "foto_usaha_path", length = 255)
    private String fotoUsahaPath;
}
