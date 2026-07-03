package com.gvn.go_survey.repository;

import java.time.LocalDate;

import com.gvn.go_survey.entity.Survey;
import org.springframework.data.jpa.domain.Specification;

public final class SurveySpecifications {

    private SurveySpecifications() {
    }

    public static Specification<Survey> hasMarketingId(Long marketingId) {
        return (root, query, cb) -> marketingId == null
                ? cb.conjunction()
                : cb.equal(root.get("marketing").get("id"), marketingId);
    }

    public static Specification<Survey> createdFrom(LocalDate startDate) {
        return (root, query, cb) -> startDate == null
                ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("createdAt"), startDate.atStartOfDay());
    }

    public static Specification<Survey> createdUntil(LocalDate endDate) {
        return (root, query, cb) -> endDate == null
                ? cb.conjunction()
                : cb.lessThan(root.get("createdAt"), endDate.plusDays(1).atStartOfDay());
    }
}
