package com.gvn.go_survey.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "master_question")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MasterQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(name = "field_key", nullable = false, unique = true, length = 50)
    private String fieldKey;

    @Column(name = "entity_name", nullable = false, length = 30)
    private String entityName;

    @Column(name = "question_text", nullable = false, length = 255)
    private String questionText;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private MasterAnswerGroup group;

    @Column(name = "is_active", nullable = false)
    private boolean active;
}
