package com.dsemanagement.model;

import java.io.Serializable;

public class DepartmentInfo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String mission;
    private String vision;
    private String history;
    private String curriculum;
    private String creditStructure;
    private String labInfo;
    private String seminarInfo;
    private String libraryResources;
    private String achievements;
    
    public DepartmentInfo() {
        this.mission = "";
        this.vision = "";
        this.history = "";
        this.curriculum = "";
        this.creditStructure = "";
        this.labInfo = "";
        this.seminarInfo = "";
        this.libraryResources = "";
        this.achievements = "";
    }
    
    // Getters and Setters
    public String getMission() {
        return mission;
    }
    
    public void setMission(String mission) {
        this.mission = mission;
    }
    
    public String getVision() {
        return vision;
    }
    
    public void setVision(String vision) {
        this.vision = vision;
    }
    
    public String getHistory() {
        return history;
    }
    
    public void setHistory(String history) {
        this.history = history;
    }
    
    public String getCurriculum() {
        return curriculum;
    }
    
    public void setCurriculum(String curriculum) {
        this.curriculum = curriculum;
    }
    
    public String getCreditStructure() {
        return creditStructure;
    }
    
    public void setCreditStructure(String creditStructure) {
        this.creditStructure = creditStructure;
    }
    
    public String getLabInfo() {
        return labInfo;
    }
    
    public void setLabInfo(String labInfo) {
        this.labInfo = labInfo;
    }
    
    public String getSeminarInfo() {
        return seminarInfo;
    }
    
    public void setSeminarInfo(String seminarInfo) {
        this.seminarInfo = seminarInfo;
    }
    
    public String getLibraryResources() {
        return libraryResources;
    }
    
    public void setLibraryResources(String libraryResources) {
        this.libraryResources = libraryResources;
    }
    
    public String getAchievements() {
        return achievements;
    }
    
    public void setAchievements(String achievements) {
        this.achievements = achievements;
    }
}

