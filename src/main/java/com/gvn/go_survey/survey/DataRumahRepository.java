package com.gvn.go_survey.survey;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataRumahRepository extends JpaRepository<DataRumah, Long> {

    Optional<DataRumah> findBySurvey_Id(Long surveyId);
}
