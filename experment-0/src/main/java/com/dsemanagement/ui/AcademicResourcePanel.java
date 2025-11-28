package com.dsemanagement.ui;

import com.dsemanagement.model.Course;
import com.dsemanagement.util.DataManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.List;

public class AcademicResourcePanel extends JPanel {
    private DataManager dataManager;
    private DefaultListModel<Course> courseListModel;
    private JList<Course> courseList;
    private JTextArea scheduleArea;
    private JComboBox<String> resourceTypeCombo;
    private JList<String> resourceList;
    
    public AcademicResourcePanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(new Color(245, 245, 250));
        
        // Top panel - Course selection
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(new TitledBorder("Courses"));
        topPanel.setBackground(Color.WHITE);
        
        courseListModel = new DefaultListModel<>();
        courseList = new JList<>(courseListModel);
        courseList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        courseList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        courseList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displayCourseDetails();
            }
        });
        
        JScrollPane courseScroll = new JScrollPane(courseList);
        
        JPanel courseButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        courseButtonPanel.setBackground(Color.WHITE);
        
        JButton addCourseBtn = createButton("Add Course", new Color(70, 130, 180));
        addCourseBtn.addActionListener(e -> showAddCourseDialog());
        
        JButton deleteCourseBtn = createButton("Delete", new Color(220, 20, 60));
        deleteCourseBtn.addActionListener(e -> deleteCourse());
        
        courseButtonPanel.add(addCourseBtn);
        courseButtonPanel.add(deleteCourseBtn);
        
        topPanel.add(courseScroll, BorderLayout.CENTER);
        topPanel.add(courseButtonPanel, BorderLayout.SOUTH);
        
        // Center panel - Schedule and Resources
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        
        // Schedule panel
        JPanel schedulePanel = new JPanel(new BorderLayout());
        schedulePanel.setBorder(new TitledBorder("Class Schedule"));
        schedulePanel.setBackground(Color.WHITE);
        
        scheduleArea = new JTextArea(10, 30);
        scheduleArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        scheduleArea.setEditable(true);
        scheduleArea.setLineWrap(true);
        
        JButton saveScheduleBtn = createButton("Save Schedule", new Color(34, 139, 34));
        saveScheduleBtn.addActionListener(e -> saveSchedule());
        
        schedulePanel.add(new JScrollPane(scheduleArea), BorderLayout.CENTER);
        schedulePanel.add(saveScheduleBtn, BorderLayout.SOUTH);
        
        // Resources panel
        JPanel resourcePanel = new JPanel(new BorderLayout());
        resourcePanel.setBorder(new TitledBorder("Academic Resources"));
        resourcePanel.setBackground(Color.WHITE);
        
        String[] resourceTypes = {"Lecture Slides", "Class Notes", "Course Outlines", 
                                   "Exam Questions", "Books & References"};
        resourceTypeCombo = new JComboBox<>(resourceTypes);
        resourceTypeCombo.addActionListener(e -> loadResources());
        
        DefaultListModel<String> resourceListModel = new DefaultListModel<>();
        resourceList = new JList<>(resourceListModel);
        resourceList.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        JPanel resourceButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        resourceButtonPanel.setBackground(Color.WHITE);
        
        JButton uploadBtn = createButton("Upload File", new Color(70, 130, 180));
        uploadBtn.addActionListener(e -> uploadFile());
        
        JButton openBtn = createButton("Open", new Color(34, 139, 34));
        openBtn.addActionListener(e -> openSelectedFile());
        
        resourceButtonPanel.add(uploadBtn);
        resourceButtonPanel.add(openBtn);
        
        resourcePanel.add(resourceTypeCombo, BorderLayout.NORTH);
        resourcePanel.add(new JScrollPane(resourceList), BorderLayout.CENTER);
        resourcePanel.add(resourceButtonPanel, BorderLayout.SOUTH);
        
        centerPanel.add(schedulePanel);
        centerPanel.add(resourcePanel);
        
        // Main layout
        JSplitPane mainSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, topPanel, centerPanel);
        mainSplit.setDividerLocation(200);
        mainSplit.setResizeWeight(0.3);
        
        add(mainSplit, BorderLayout.CENTER);
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 30));
        return button;
    }
    
    private void displayCourseDetails() {
        Course selected = courseList.getSelectedValue();
        if (selected != null) {
            scheduleArea.setText(selected.getSchedule());
        }
    }
    
    private void showAddCourseDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add Course", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField code = new JTextField(20);
        JTextField name = new JTextField(20);
        JTextField credits = new JTextField(20);
        JTextField semester = new JTextField(20);
        JTextField instructor = new JTextField(20);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Course Code:"), gbc);
        gbc.gridx = 1;
        panel.add(code, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Course Name:"), gbc);
        gbc.gridx = 1;
        panel.add(name, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Credits:"), gbc);
        gbc.gridx = 1;
        panel.add(credits, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Semester:"), gbc);
        gbc.gridx = 1;
        panel.add(semester, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Instructor:"), gbc);
        gbc.gridx = 1;
        panel.add(instructor, gbc);
        
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> {
            try {
                int creditValue = Integer.parseInt(credits.getText());
                Course course = new Course(code.getText(), name.getText(), creditValue,
                        semester.getText(), instructor.getText());
                courseListModel.addElement(course);
                saveData();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid number for credits!");
            }
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addBtn);
        buttonPanel.add(new JButton(new AbstractAction("Cancel") {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        }));
        
        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void deleteCourse() {
        int index = courseList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this course?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            courseListModel.remove(index);
            saveData();
        }
    }
    
    private void saveSchedule() {
        Course selected = courseList.getSelectedValue();
        if (selected != null) {
            selected.setSchedule(scheduleArea.getText());
            saveData();
            JOptionPane.showMessageDialog(this, "Schedule saved successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a course first!");
        }
    }
    
    private void loadResources() {
        DefaultListModel<String> model = (DefaultListModel<String>) resourceList.getModel();
        model.clear();
        
        String resourceType = (String) resourceTypeCombo.getSelectedItem();
        String folderName = resourceType.toLowerCase().replace(" ", "_");
        File folder = new File(dataManager.getResourcesDirectory() + "/" + folderName);
        
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        model.addElement(file.getName());
                    }
                }
            }
        }
    }
    
    private void uploadFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select File to Upload");
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String resourceType = (String) resourceTypeCombo.getSelectedItem();
            String folderName = resourceType.toLowerCase().replace(" ", "_");
            File destFolder = new File(dataManager.getResourcesDirectory() + "/" + folderName);
            
            if (!destFolder.exists()) {
                destFolder.mkdirs();
            }
            
            try {
                java.nio.file.Files.copy(selectedFile.toPath(),
                        new File(destFolder, selectedFile.getName()).toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                JOptionPane.showMessageDialog(this, "File uploaded successfully!");
                loadResources();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error uploading file: " + e.getMessage());
            }
        }
    }
    
    private void openSelectedFile() {
        String selected = resourceList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a file to open!");
            return;
        }
        
        String resourceType = (String) resourceTypeCombo.getSelectedItem();
        String folderName = resourceType.toLowerCase().replace(" ", "_");
        File file = new File(dataManager.getResourcesDirectory() + "/" + folderName + "/" + selected);
        
        if (file.exists()) {
            try {
                Desktop.getDesktop().open(file);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error opening file: " + e.getMessage());
            }
        }
    }
    
    public void refreshData() {
        courseListModel.clear();
        List<Course> courses = dataManager.loadCourses();
        for (Course course : courses) {
            courseListModel.addElement(course);
        }
        loadResources();
    }
    
    public void saveData() {
        List<Course> courses = new java.util.ArrayList<>();
        for (int i = 0; i < courseListModel.size(); i++) {
            courses.add(courseListModel.getElementAt(i));
        }
        dataManager.saveCourses(courses);
    }
}

