package com.gvn.go_survey.survey;

import com.gvn.go_survey.master.MasterAnswer;
import com.gvn.go_survey.master.MasterQuestion;

public record CodedAnswerWithFoto(String codeQuestion, String codeAnswer, String value, String fotoUrl) {

    public static CodedAnswerWithFoto of(MasterQuestion question, MasterAnswer answer, String fotoUrl) {
        return new CodedAnswerWithFoto(question.getCode(), answer.getCode(), answer.getValue(), fotoUrl);
    }
}
