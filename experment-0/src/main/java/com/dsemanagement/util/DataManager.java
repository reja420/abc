package com.dsemanagement.util;

import com.dsemanagement.model.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String DATA_DIR = "data";
    private static final String FACULTY_FILE = DATA_DIR + "/faculty.dat";
    private static final String NOTICES_FILE = DATA_DIR + "/notices.dat";
    private static final String COURSES_FILE = DATA_DIR + "/courses.dat";
    private static final String DEPARTMENT_FILE = DATA_DIR + "/department.dat";
    private static final String STUDENTS_FILE = DATA_DIR + "/students.dat";
    private static final String RESOURCES_DIR = DATA_DIR + "/resources";
    
    public DataManager() {
        createDirectories();
    }
    
    private void createDirectories() {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
            Files.createDirectories(Paths.get(RESOURCES_DIR));
            Files.createDirectories(Paths.get(RESOURCES_DIR + "/lecture_slides"));
            Files.createDirectories(Paths.get(RESOURCES_DIR + "/class_notes"));
            Files.createDirectories(Paths.get(RESOURCES_DIR + "/course_outlines"));
            Files.createDirectories(Paths.get(RESOURCES_DIR + "/exam_questions"));
            Files.createDirectories(Paths.get(RESOURCES_DIR + "/books_references"));
        } catch (IOException e) {
            System.err.println("Error creating directories: " + e.getMessage());
        }
    }
    
    // Faculty Management
    @SuppressWarnings("unchecked")
    public List<Faculty> loadFaculty() {
        File file = new File(FACULTY_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Faculty>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading faculty: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public void saveFaculty(List<Faculty> facultyList) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FACULTY_FILE))) {
            oos.writeObject(facultyList);
        } catch (IOException e) {
            System.err.println("Error saving faculty: " + e.getMessage());
        }
    }
    
    // Notice Management
    @SuppressWarnings("unchecked")
    public List<Notice> loadNotices() {
        File file = new File(NOTICES_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Notice>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading notices: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public void saveNotices(List<Notice> notices) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOTICES_FILE))) {
            oos.writeObject(notices);
        } catch (IOException e) {
            System.err.println("Error saving notices: " + e.getMessage());
        }
    }
    
    // Course Management
    @SuppressWarnings("unchecked")
    public List<Course> loadCourses() {
        File file = new File(COURSES_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Course>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading courses: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public void saveCourses(List<Course> courses) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(COURSES_FILE))) {
            oos.writeObject(courses);
        } catch (IOException e) {
            System.err.println("Error saving courses: " + e.getMessage());
        }
    }
    
    // Department Info Management
    public DepartmentInfo loadDepartmentInfo() {
        File file = new File(DEPARTMENT_FILE);
        if (!file.exists()) {
            return new DepartmentInfo();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (DepartmentInfo) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading department info: " + e.getMessage());
            return new DepartmentInfo();
        }
    }
    
    public void saveDepartmentInfo(DepartmentInfo deptInfo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DEPARTMENT_FILE))) {
            oos.writeObject(deptInfo);
        } catch (IOException e) {
            System.err.println("Error saving department info: " + e.getMessage());
        }
    }
    
    // Student Management
    @SuppressWarnings("unchecked")
    public List<Student> loadStudents() {
        File file = new File(STUDENTS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public void saveStudents(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STUDENTS_FILE))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }
    
    public String getResourcesDirectory() {
        return RESOURCES_DIR;
    }
}

