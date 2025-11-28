package com.dsemanagement.ui;

import com.dsemanagement.model.Faculty;
import com.dsemanagement.util.DataManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FacultyPanel extends JPanel {
    private DataManager dataManager;
    private DefaultListModel<Faculty> listModel;
    private JList<Faculty> facultyList;
    private JTextArea detailsArea;
    
    // Form fields
    private JTextField idField, nameField, designationField, emailField, phoneField;
    private JTextField officeHoursField, consultationField, qualificationsField;
    private JTextArea researchAreaArea, publicationsArea;
    
    public FacultyPanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(new Color(245, 245, 250));
        
        // Left panel - List
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(new TitledBorder("Faculty List"));
        leftPanel.setBackground(Color.WHITE);
        
        listModel = new DefaultListModel<>();
        facultyList = new JList<>(listModel);
        facultyList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        facultyList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        facultyList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displayFacultyDetails();
            }
        });
        
        JScrollPane listScroll = new JScrollPane(facultyList);
        listScroll.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JPanel listButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        listButtonPanel.setBackground(Color.WHITE);
        
        JButton addButton = createButton("Add New", new Color(70, 130, 180));
        addButton.addActionListener(e -> showAddFacultyDialog());
        
        JButton editButton = createButton("Edit", new Color(34, 139, 34));
        editButton.addActionListener(e -> editSelectedFaculty());
        
        JButton deleteButton = createButton("Delete", new Color(220, 20, 60));
        deleteButton.addActionListener(e -> deleteSelectedFaculty());
        
        listButtonPanel.add(addButton);
        listButtonPanel.add(editButton);
        listButtonPanel.add(deleteButton);
        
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
        panel.setBorder(new TitledBorder("Faculty Details"));
        panel.setBackground(Color.WHITE);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Form fields
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Faculty ID:"), gbc);
        gbc.gridx = 1;
        idField = new JTextField(20);
        formPanel.add(idField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Designation:"), gbc);
        gbc.gridx = 1;
        designationField = new JTextField(20);
        formPanel.add(designationField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        formPanel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        formPanel.add(phoneField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Office Hours:"), gbc);
        gbc.gridx = 1;
        officeHoursField = new JTextField(20);
        formPanel.add(officeHoursField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Consultation Time:"), gbc);
        gbc.gridx = 1;
        consultationField = new JTextField(20);
        formPanel.add(consultationField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(new JLabel("Qualifications:"), gbc);
        gbc.gridx = 1;
        qualificationsField = new JTextField(20);
        formPanel.add(qualificationsField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 8;
        formPanel.add(new JLabel("Research Area:"), gbc);
        gbc.gridx = 1;
        researchAreaArea = new JTextArea(3, 20);
        researchAreaArea.setLineWrap(true);
        formPanel.add(new JScrollPane(researchAreaArea), gbc);
        
        gbc.gridx = 0; gbc.gridy = 9;
        formPanel.add(new JLabel("Publications:"), gbc);
        gbc.gridx = 1;
        publicationsArea = new JTextArea(3, 20);
        publicationsArea.setLineWrap(true);
        formPanel.add(new JScrollPane(publicationsArea), gbc);
        
        JButton saveButton = createButton("Save Changes", new Color(70, 130, 180));
        saveButton.addActionListener(e -> saveFacultyDetails());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(saveButton);
        
        panel.add(formPanel, BorderLayout.CENTER);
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
    
    private void displayFacultyDetails() {
        Faculty selected = facultyList.getSelectedValue();
        if (selected != null) {
            idField.setText(selected.getFacultyId());
            nameField.setText(selected.getName());
            designationField.setText(selected.getDesignation());
            emailField.setText(selected.getEmail());
            phoneField.setText(selected.getPhone());
            officeHoursField.setText(selected.getOfficeHours());
            consultationField.setText(selected.getConsultationTime());
            qualificationsField.setText(selected.getQualifications());
            researchAreaArea.setText(selected.getResearchArea());
            publicationsArea.setText(selected.getPublications());
        }
    }
    
    private void showAddFacultyDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Faculty", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField id = new JTextField(25);
        JTextField name = new JTextField(25);
        JTextField designation = new JTextField(25);
        JTextField email = new JTextField(25);
        JTextField phone = new JTextField(25);
        JTextField officeHours = new JTextField(25);
        JTextField consultation = new JTextField(25);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Faculty ID:"), gbc);
        gbc.gridx = 1;
        panel.add(id, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(name, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Designation:"), gbc);
        gbc.gridx = 1;
        panel.add(designation, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        panel.add(email, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        panel.add(phone, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("Office Hours:"), gbc);
        gbc.gridx = 1;
        panel.add(officeHours, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(new JLabel("Consultation Time:"), gbc);
        gbc.gridx = 1;
        panel.add(consultation, gbc);
        
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> {
            if (id.getText().trim().isEmpty() || name.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill in required fields!");
                return;
            }
            Faculty faculty = new Faculty(id.getText(), name.getText(), designation.getText(),
                    email.getText(), phone.getText(), officeHours.getText(), consultation.getText());
            listModel.addElement(faculty);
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
    
    private void editSelectedFaculty() {
        if (facultyList.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Please select a faculty member to edit!");
            return;
        }
        displayFacultyDetails();
    }
    
    private void saveFacultyDetails() {
        Faculty selected = facultyList.getSelectedValue();
        if (selected != null) {
            selected.setFacultyId(idField.getText());
            selected.setName(nameField.getText());
            selected.setDesignation(designationField.getText());
            selected.setEmail(emailField.getText());
            selected.setPhone(phoneField.getText());
            selected.setOfficeHours(officeHoursField.getText());
            selected.setConsultationTime(consultationField.getText());
            selected.setQualifications(qualificationsField.getText());
            selected.setResearchArea(researchAreaArea.getText());
            selected.setPublications(publicationsArea.getText());
            
            facultyList.repaint();
            saveData();
            JOptionPane.showMessageDialog(this, "Faculty information saved successfully!");
        }
    }
    
    private void deleteSelectedFaculty() {
        int index = facultyList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select a faculty member to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this faculty member?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            listModel.remove(index);
            saveData();
        }
    }
    
    public void refreshData() {
        listModel.clear();
        List<Faculty> facultyList = dataManager.loadFaculty();
        for (Faculty faculty : facultyList) {
            listModel.addElement(faculty);
        }
    }
    
    public void saveData() {
        List<Faculty> facultyList = new java.util.ArrayList<>();
        for (int i = 0; i < listModel.size(); i++) {
            facultyList.add(listModel.getElementAt(i));
        }
        dataManager.saveFaculty(facultyList);
    }
}

