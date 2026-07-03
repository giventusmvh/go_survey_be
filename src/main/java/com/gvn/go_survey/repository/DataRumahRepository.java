package com.gvn.go_survey.repository;

import java.util.Optional;
import com.gvn.go_survey.entity.DataRumah;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataRumahRepository extends JpaRepository<DataRumah, Long> {

    Optional<DataRumah> findBySurvey_Id(Long surveyId);
}
