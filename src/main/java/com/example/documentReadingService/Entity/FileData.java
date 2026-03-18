package com.example.documentReadingService.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class FileData {
String fileName;
String fileType;
public String getFileName() {
    return fileName;
}
public void setFileName(String fileName) {
    this.fileName = fileName;
}
public String getFileType() {
    return fileType;
}
public void setFileType(String fileType) {
    this.fileType = fileType;
}
public String getFilePath() {
    return filePath;
}
public void setFilePath(String filePath) {
    this.filePath = filePath;
}

public int getFileSize() {
    return fileSize;
}
public void setFileSize(int fileSize) {
    this.fileSize = fileSize;
}

String filePath;
int fileSize;
}
