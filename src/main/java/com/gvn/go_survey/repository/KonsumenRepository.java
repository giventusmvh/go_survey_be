package com.gvn.go_survey.repository;

import java.util.Optional;
import com.gvn.go_survey.entity.Konsumen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KonsumenRepository extends JpaRepository<Konsumen, Long> {

    Optional<Konsumen> findBySurvey_Id(Long surveyId);
}
