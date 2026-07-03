package com.gvn.go_survey.master;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MasterQuestionRepository extends JpaRepository<MasterQuestion, Long> {

    Optional<MasterQuestion> findByFieldKeyAndActiveTrue(String fieldKey);
}
