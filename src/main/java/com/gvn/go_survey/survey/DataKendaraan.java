package com.gvn.go_survey.survey;

import com.gvn.go_survey.master.MasterAnswer;
import com.gvn.go_survey.master.MasterVehicleBrand;
import com.gvn.go_survey.master.MasterVehicleType;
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
@Table(name = "data_kendaraan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataKendaraan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "survey_id", nullable = false, unique = true)
    private Survey survey;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private MasterVehicleBrand brand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id", nullable = false)
    private MasterVehicleType type;

    @Column(nullable = false)
    private int tahun;

    @Column(nullable = false, length = 50)
    private String warna;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tujuan_kredit_answer_id", nullable = false)
    private MasterAnswer tujuanKreditAnswer;
}
