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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "data_rumah")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataRumah {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "survey_id", nullable = false, unique = true)
    private Survey survey;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bukti_rumah_answer_id", nullable = false)
    private MasterAnswer buktiRumahAnswer;

    @Column(name = "bukti_rumah_foto_path", length = 255)
    private String buktiRumahFotoPath;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kepemilikan_rumah_answer_id", nullable = false)
    private MasterAnswer kepemilikanRumahAnswer;

    @Column(name = "lama_tinggal_tahun", nullable = false)
    private int lamaTinggalTahun;
}
