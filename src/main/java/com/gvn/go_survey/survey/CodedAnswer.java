package com.gvn.go_survey.survey;

import com.gvn.go_survey.master.MasterAnswer;
import com.gvn.go_survey.master.MasterQuestion;

public record CodedAnswer(String codeQuestion, String codeAnswer, String value) {

    public static CodedAnswer of(MasterQuestion question, MasterAnswer answer) {
        return new CodedAnswer(question.getCode(), answer.getCode(), answer.getValue());
    }
}
