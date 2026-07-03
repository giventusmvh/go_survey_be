package com.gvn.go_survey.survey;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataKendaraanRepository extends JpaRepository<DataKendaraan, Long> {

    Optional<DataKendaraan> findBySurvey_Id(Long surveyId);
}
