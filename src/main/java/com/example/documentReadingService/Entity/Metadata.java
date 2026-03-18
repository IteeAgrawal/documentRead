package com.example.documentReadingService.Entity;

import java.util.List;

public class Metadata {
private String batchId;
    private String sourceSystem;
    private String targetTopic;
    public String getBatchId() {
        return batchId;
    }
    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }
    public String getSourceSystem() {
        return sourceSystem;
    }
    public void setSourceSystem(String sourceSystem) {
        this.sourceSystem = sourceSystem;
    }
    public String getTargetTopic() {
        return targetTopic;
    }
    public void setTargetTopic(String targetTopic) {
        this.targetTopic = targetTopic;
    }
    public String getFileLocation() {
        return fileLocation;
    }
    public void setFileLocation(String fileLocation) {
        this.fileLocation = fileLocation;
    }
    public List<FileData> getFiles() {
        return files;
    }
    public void setFiles(List<FileData> files) {
        this.files = files;
    }
    public String getCreatedBy() {
        return createdBy;
    }
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
    public String getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
    private String fileLocation;
    private List<FileData> files;
    private String createdBy;
    private String createdDate;
}
