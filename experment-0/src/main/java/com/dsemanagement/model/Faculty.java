package com.dsemanagement.model;

import java.io.Serializable;

public class Faculty implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String facultyId;
    private String name;
    private String designation;
    private String email;
    private String phone;
    private String officeHours;
    private String consultationTime;
    private String qualifications;
    private String researchArea;
    private String publications;
    private String profileImagePath;
    
    public Faculty() {
    }
    
    public Faculty(String facultyId, String name, String designation, String email, 
                   String phone, String officeHours, String consultationTime) {
        this.facultyId = facultyId;
        this.name = name;
        this.designation = designation;
        this.email = email;
        this.phone = phone;
        this.officeHours = officeHours;
        this.consultationTime = consultationTime;
        this.qualifications = "";
        this.researchArea = "";
        this.publications = "";
        this.profileImagePath = "";
    }
    
    // Getters and Setters
    public String getFacultyId() {
        return facultyId;
    }
    
    public void setFacultyId(String facultyId) {
        this.facultyId = facultyId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDesignation() {
        return designation;
    }
    
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getOfficeHours() {
        return officeHours;
    }
    
    public void setOfficeHours(String officeHours) {
        this.officeHours = officeHours;
    }
    
    public String getConsultationTime() {
        return consultationTime;
    }
    
    public void setConsultationTime(String consultationTime) {
        this.consultationTime = consultationTime;
    }
    
    public String getQualifications() {
        return qualifications;
    }
    
    public void setQualifications(String qualifications) {
        this.qualifications = qualifications;
    }
    
    public String getResearchArea() {
        return researchArea;
    }
    
    public void setResearchArea(String researchArea) {
        this.researchArea = researchArea;
    }
    
    public String getPublications() {
        return publications;
    }
    
    public void setPublications(String publications) {
        this.publications = publications;
    }
    
    public String getProfileImagePath() {
        return profileImagePath;
    }
    
    public void setProfileImagePath(String profileImagePath) {
        this.profileImagePath = profileImagePath;
    }
    
    @Override
    public String toString() {
        return name + " - " + designation;
    }
}

