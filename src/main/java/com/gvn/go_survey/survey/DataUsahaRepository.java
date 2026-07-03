package com.gvn.go_survey.survey;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataUsahaRepository extends JpaRepository<DataUsaha, Long> {

    Optional<DataUsaha> findBySurvey_Id(Long surveyId);
}
