package com.gvn.go_survey.repository;

import java.util.List;
import com.gvn.go_survey.dto.response.QuestionAnswerView;
import com.gvn.go_survey.entity.MasterAnswer;
import com.gvn.go_survey.entity.MasterQuestion;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MasterAnswerRepository extends JpaRepository<MasterAnswer, Long> {

    @Query("""
            SELECT new com.gvn.go_survey.dto.response.QuestionAnswerView(
                a.id, q.code, a.code, a.value, a.active, a.createdAt)
            FROM MasterAnswer a
            JOIN MasterQuestion q ON q.group.id = a.group.id
            WHERE a.active = true AND q.active = true
            ORDER BY q.code, a.sortOrder
            """)
    List<QuestionAnswerView> findQuestionAnswerView();

    Optional<MasterAnswer> findByGroup_GroupCodeAndCodeAndActiveTrue(String groupCode, String code);
}
