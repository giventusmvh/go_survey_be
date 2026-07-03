package com.gvn.go_survey.repository;

import java.util.Optional;
import com.gvn.go_survey.entity.MasterQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MasterQuestionRepository extends JpaRepository<MasterQuestion, Long> {

    Optional<MasterQuestion> findByFieldKeyAndActiveTrue(String fieldKey);
}
