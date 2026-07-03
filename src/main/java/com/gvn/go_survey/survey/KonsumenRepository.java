package com.gvn.go_survey.survey;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KonsumenRepository extends JpaRepository<Konsumen, Long> {

    Optional<Konsumen> findBySurvey_Id(Long surveyId);
}
