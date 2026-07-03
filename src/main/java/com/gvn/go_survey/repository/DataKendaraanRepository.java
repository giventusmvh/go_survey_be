package com.gvn.go_survey.repository;

import java.util.Optional;
import com.gvn.go_survey.entity.DataKendaraan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataKendaraanRepository extends JpaRepository<DataKendaraan, Long> {

    Optional<DataKendaraan> findBySurvey_Id(Long surveyId);
}
