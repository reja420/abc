package com.dsemanagement.ui;

import com.dsemanagement.model.Student;
import com.dsemanagement.util.DataManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class StudentPanel extends JPanel {
    private DataManager dataManager;
    private DefaultListModel<Student> listModel;
    private JList<Student> studentList;
    
    // Form fields
    private JTextField idField, nameField, emailField, phoneField;
    private JTextField semesterField, batchField, sessionField;
    private JTextArea addressArea;
    private JTextField emergencyContactField, emergencyPhoneField;
    private JTextField bloodGroupField, dateOfBirthField;
    
    public StudentPanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(new Color(245, 245, 250));
        
        // Left panel - List
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(new TitledBorder("Student List"));
        leftPanel.setBackground(Color.WHITE);
        
        listModel = new DefaultListModel<>();
        studentList = new JList<>(listModel);
        studentList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        studentList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displayStudentDetails();
            }
        });
        
        JScrollPane listScroll = new JScrollPane(studentList);
        listScroll.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JPanel listButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        listButtonPanel.setBackground(Color.WHITE);
        
        JButton addButton = createButton("Add New", new Color(70, 130, 180));
        addButton.addActionListener(e -> showAddStudentDialog());
        
        JButton editButton = createButton("Edit", new Color(34, 139, 34));
        editButton.addActionListener(e -> editSelectedStudent());
        
        JButton deleteButton = createButton("Delete", new Color(220, 20, 60));
        deleteButton.addActionListener(e -> deleteSelectedStudent());
        
        JButton searchButton = createButton("Search", new Color(255, 140, 0));
        searchButton.addActionListener(e -> showSearchDialog());
        
        listButtonPanel.add(addButton);
        listButtonPanel.add(editButton);
        listButtonPanel.add(deleteButton);
        listButtonPanel.add(searchButton);
        
        leftPanel.add(listScroll, BorderLayout.CENTER);
        leftPanel.add(listButtonPanel, BorderLayout.SOUTH);
        
        // Right panel - Details
        JPanel rightPanel = createDetailsPanel();
        
        // Split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(300);
        splitPane.setResizeWeight(0.3);
        
        add(splitPane, BorderLayout.CENTER);
    }
    
    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Student Details"));
        panel.setBackground(Color.WHITE);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Basic Information
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        idField = new JTextField(20);
        formPanel.add(idField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        emailField = new JTextField(20);
        formPanel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        phoneField = new JTextField(20);
        formPanel.add(phoneField, gbc);
        
        // Academic Information
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        formPanel.add(new JLabel("Semester:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        semesterField = new JTextField(20);
        formPanel.add(semesterField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        formPanel.add(new JLabel("Batch:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        batchField = new JTextField(20);
        formPanel.add(batchField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0;
        formPanel.add(new JLabel("Session:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        sessionField = new JTextField(20);
        formPanel.add(sessionField, gbc);
        
        // Address
        gbc.gridx = 0; gbc.gridy = 7; gbc.weightx = 0;
        formPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2; gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        addressArea = new JTextArea(3, 20);
        addressArea.setLineWrap(true);
        formPanel.add(new JScrollPane(addressArea), gbc);
        
        // Emergency Contact
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 1; gbc.weightx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(new JLabel("Emergency Contact:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        emergencyContactField = new JTextField(20);
        formPanel.add(emergencyContactField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 10; gbc.weightx = 0;
        formPanel.add(new JLabel("Emergency Phone:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        emergencyPhoneField = new JTextField(20);
        formPanel.add(emergencyPhoneField, gbc);
        
        // Additional Info
        gbc.gridx = 0; gbc.gridy = 11; gbc.weightx = 0;
        formPanel.add(new JLabel("Blood Group:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        bloodGroupField = new JTextField(20);
        formPanel.add(bloodGroupField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 12; gbc.weightx = 0;
        formPanel.add(new JLabel("Date of Birth:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        dateOfBirthField = new JTextField(20);
        formPanel.add(dateOfBirthField, gbc);
        
        JButton saveButton = createButton("Save Changes", new Color(70, 130, 180));
        saveButton.addActionListener(e -> saveStudentDetails());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(saveButton);
        
        JScrollPane formScroll = new JScrollPane(formPanel);
        formScroll.setBorder(BorderFactory.createEmptyBorder());
        
        panel.add(formScroll, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(100, 30));
        return button;
    }
    
    private void displayStudentDetails() {
        Student selected = studentList.getSelectedValue();
        if (selected != null) {
            idField.setText(selected.getStudentId());
            nameField.setText(selected.getName());
            emailField.setText(selected.getEmail());
            phoneField.setText(selected.getPhone());
            semesterField.setText(selected.getSemester());
            batchField.setText(selected.getBatch());
            sessionField.setText(selected.getSession());
            addressArea.setText(selected.getAddress());
            emergencyContactField.setText(selected.getEmergencyContact());
            emergencyPhoneField.setText(selected.getEmergencyPhone());
            bloodGroupField.setText(selected.getBloodGroup());
            dateOfBirthField.setText(selected.getDateOfBirth());
        }
    }
    
    private void showAddStudentDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Student", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField id = new JTextField(25);
        JTextField name = new JTextField(25);
        JTextField email = new JTextField(25);
        JTextField phone = new JTextField(25);
        JTextField semester = new JTextField(25);
        JTextField batch = new JTextField(25);
        JTextField session = new JTextField(25);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(id, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(name, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(email, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(phone, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        panel.add(new JLabel("Semester:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(semester, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        panel.add(new JLabel("Batch:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(batch, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0;
        panel.add(new JLabel("Session:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(session, gbc);
        
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> {
            if (id.getText().trim().isEmpty() || name.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill in Student ID and Name!");
                return;
            }
            Student student = new Student(id.getText(), name.getText(), email.getText(),
                    phone.getText(), semester.getText(), batch.getText(), session.getText());
            listModel.addElement(student);
            saveData();
            dialog.dispose();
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
    
    private void editSelectedStudent() {
        if (studentList.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to edit!");
            return;
        }
        displayStudentDetails();
    }
    
    private void saveStudentDetails() {
        Student selected = studentList.getSelectedValue();
        if (selected != null) {
            selected.setStudentId(idField.getText());
            selected.setName(nameField.getText());
            selected.setEmail(emailField.getText());
            selected.setPhone(phoneField.getText());
            selected.setSemester(semesterField.getText());
            selected.setBatch(batchField.getText());
            selected.setSession(sessionField.getText());
            selected.setAddress(addressArea.getText());
            selected.setEmergencyContact(emergencyContactField.getText());
            selected.setEmergencyPhone(emergencyPhoneField.getText());
            selected.setBloodGroup(bloodGroupField.getText());
            selected.setDateOfBirth(dateOfBirthField.getText());
            
            studentList.repaint();
            saveData();
            JOptionPane.showMessageDialog(this, "Student information saved successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a student to edit!");
        }
    }
    
    private void deleteSelectedStudent() {
        int index = studentList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this student?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            listModel.remove(index);
            saveData();
        }
    }
    
    private void showSearchDialog() {
        String searchTerm = JOptionPane.showInputDialog(this, "Enter Student ID or Name to search:");
        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            searchTerm = searchTerm.toLowerCase();
            for (int i = 0; i < listModel.size(); i++) {
                Student student = listModel.getElementAt(i);
                if (student.getStudentId().toLowerCase().contains(searchTerm) ||
                    student.getName().toLowerCase().contains(searchTerm)) {
                    studentList.setSelectedIndex(i);
                    studentList.ensureIndexIsVisible(i);
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "No student found matching: " + searchTerm);
        }
    }
    
    public void refreshData() {
        listModel.clear();
        List<Student> students = dataManager.loadStudents();
        for (Student student : students) {
            listModel.addElement(student);
        }
    }
    
    public void saveData() {
        List<Student> students = new java.util.ArrayList<>();
        for (int i = 0; i < listModel.size(); i++) {
            students.add(listModel.getElementAt(i));
        }
        dataManager.saveStudents(students);
    }
}

