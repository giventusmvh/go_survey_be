package com.gvn.go_survey.repository;

import java.util.Optional;
import com.gvn.go_survey.entity.DataUsaha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataUsahaRepository extends JpaRepository<DataUsaha, Long> {

    Optional<DataUsaha> findBySurvey_Id(Long surveyId);
}
