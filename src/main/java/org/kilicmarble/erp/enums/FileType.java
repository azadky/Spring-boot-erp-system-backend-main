package org.kilicmarble.erp.enums;

public enum FileType {
    IMAGE("image/"),
    VIDEO("video/"),
    AUDIO("audio/"),
    TEXT("text/"),
    PDF("application/pdf"),
    EXCEL("application/vnd.ms-excel"),
    EXCEL_XLSX("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"),
    WORD_DOC("application/msword"),
    WORD_DOCX("application/vnd.openxmlformats-officedocument.wordprocessingml.document");

    private final String mimeType;

    FileType(String mimeType) {
        this.mimeType = mimeType;
    }

    public String getMimeType() {
        return mimeType;
    }
}
