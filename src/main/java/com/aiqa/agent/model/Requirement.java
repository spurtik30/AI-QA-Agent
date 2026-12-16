
package com.aiqa.agent.model;

public class Requirement {

    // Stores the source file name
    private String fileName;

    // Stores the actual requirement text
    private String content;

    // Stores the file type, such as TXT or PDF
    private String fileType;

    // Constructor initializes the three fields
    public Requirement(String fileName, String content, String fileType) {
        this.fileName = fileName;
        this.content = content;
        this.fileType = fileType;
    }

    // Getter for file name
    public String getFileName() {
        return fileName;
    }

    // Getter for requirement content
    public String getContent() {
        return content;
    }

    // Getter for file type
    public String getFileType() {
        return fileType;
    }
}
