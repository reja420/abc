package com.dsemanagement.model;

import java.io.Serializable;

public class Notice implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String noticeId;
    private String title;
    private String content;
    private String date;
    private String category; // Official, Important, Class Cancellation, Exam, Event
    private boolean isImportant;
    private String postedBy;
    
    public Notice() {
    }
    
    public Notice(String noticeId, String title, String content, String date, 
                  String category, boolean isImportant, String postedBy) {
        this.noticeId = noticeId;
        this.title = title;
        this.content = content;
        this.date = date;
        this.category = category;
        this.isImportant = isImportant;
        this.postedBy = postedBy;
    }
    
    // Getters and Setters
    public String getNoticeId() {
        return noticeId;
    }
    
    public void setNoticeId(String noticeId) {
        this.noticeId = noticeId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public boolean isImportant() {
        return isImportant;
    }
    
    public void setImportant(boolean important) {
        isImportant = important;
    }
    
    public String getPostedBy() {
        return postedBy;
    }
    
    public void setPostedBy(String postedBy) {
        this.postedBy = postedBy;
    }
    
    @Override
    public String toString() {
        return title + " (" + date + ")";
    }
}

