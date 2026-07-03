package com.gvn.go_survey.entity;

public enum FileCategory {
    RUMAH("rumah"),
    USAHA("usaha"),
    PEKERJAAN("pekerjaan");

    private final String folderName;

    FileCategory(String folderName) {
        this.folderName = folderName;
    }

    public String folderName() {
        return folderName;
    }
}
