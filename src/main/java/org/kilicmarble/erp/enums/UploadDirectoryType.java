package org.kilicmarble.erp.enums;

public enum UploadDirectoryType {
    IMAGE("images/");


    private final String directoryName;

    UploadDirectoryType(String mimeType) {
        this.directoryName = mimeType;
    }
    public String getDirectoryName() {
        return directoryName;
    }
}
