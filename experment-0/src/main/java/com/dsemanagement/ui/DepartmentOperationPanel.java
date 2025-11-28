package com.dsemanagement.ui;

import com.dsemanagement.model.DepartmentInfo;
import com.dsemanagement.util.DataManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class DepartmentOperationPanel extends JPanel {
    private DataManager dataManager;
    private JTabbedPane infoTabs;
    private JTextArea missionArea, visionArea, historyArea, curriculumArea;
    private JTextArea creditArea, labArea, seminarArea, libraryArea, achievementsArea;
    
    public DepartmentOperationPanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(new Color(245, 245, 250));
        
        infoTabs = new JTabbedPane(JTabbedPane.TOP);
        infoTabs.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        // Mission & Vision Tab
        JTextArea[] missionVisionAreas = new JTextArea[2];
        JPanel missionVisionPanel = createTextAreaPanel("Mission", "Vision", missionVisionAreas);
        missionArea = missionVisionAreas[0];
        visionArea = missionVisionAreas[1];
        infoTabs.addTab("Mission & Vision", missionVisionPanel);
        
        // History Tab
        historyArea = new JTextArea(20, 50);
        JPanel historyPanel = createSingleTextAreaPanel("History", historyArea);
        infoTabs.addTab("History", historyPanel);
        
        // Curriculum Tab
        curriculumArea = new JTextArea(20, 50);
        JPanel curriculumPanel = createSingleTextAreaPanel("Curriculum", curriculumArea);
        infoTabs.addTab("Curriculum", curriculumPanel);
        
        // Credit Structure Tab
        creditArea = new JTextArea(20, 50);
        JPanel creditPanel = createSingleTextAreaPanel("Credit Structure", creditArea);
        infoTabs.addTab("Credit Structure", creditPanel);
        
        // Lab Information Tab
        labArea = new JTextArea(20, 50);
        JPanel labPanel = createSingleTextAreaPanel("Lab Information", labArea);
        infoTabs.addTab("Lab Information", labPanel);
        
        // Seminar & Library Tab
        JTextArea[] seminarLibraryAreas = new JTextArea[2];
        JPanel seminarLibraryPanel = createTextAreaPanel("Seminar Information", "Library Resources", seminarLibraryAreas);
        seminarArea = seminarLibraryAreas[0];
        libraryArea = seminarLibraryAreas[1];
        infoTabs.addTab("Seminar & Library", seminarLibraryPanel);
        
        // Achievements Tab
        achievementsArea = new JTextArea(20, 50);
        JPanel achievementsPanel = createSingleTextAreaPanel("Department Achievements", achievementsArea);
        infoTabs.addTab("Achievements", achievementsPanel);
        
        // Save button panel
        JPanel savePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        savePanel.setBackground(new Color(245, 245, 250));
        
        JButton saveButton = createButton("Save All Changes", new Color(70, 130, 180));
        saveButton.addActionListener(e -> saveDepartmentInfo());
        savePanel.add(saveButton);
        
        add(infoTabs, BorderLayout.CENTER);
        add(savePanel, BorderLayout.SOUTH);
    }
    
    private JPanel createSingleTextAreaPanel(String title, JTextArea textArea) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder(title));
        panel.setBackground(Color.WHITE);
        
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createTextAreaPanel(String title1, String title2, JTextArea[] areas) {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.setBackground(Color.WHITE);
        
        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.setBorder(new TitledBorder(title1));
        panel1.setBackground(Color.WHITE);
        
        JTextArea area1 = new JTextArea(20, 25);
        area1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area1.setLineWrap(true);
        area1.setWrapStyleWord(true);
        area1.setBorder(new EmptyBorder(10, 10, 10, 10));
        areas[0] = area1;
        
        panel1.add(new JScrollPane(area1), BorderLayout.CENTER);
        
        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.setBorder(new TitledBorder(title2));
        panel2.setBackground(Color.WHITE);
        
        JTextArea area2 = new JTextArea(20, 25);
        area2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area2.setLineWrap(true);
        area2.setWrapStyleWord(true);
        area2.setBorder(new EmptyBorder(10, 10, 10, 10));
        areas[1] = area2;
        
        panel2.add(new JScrollPane(area2), BorderLayout.CENTER);
        
        panel.add(panel1);
        panel.add(panel2);
        
        return panel;
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 40));
        return button;
    }
    
    private void saveDepartmentInfo() {
        DepartmentInfo deptInfo = new DepartmentInfo();
        deptInfo.setMission(missionArea.getText());
        deptInfo.setVision(visionArea.getText());
        deptInfo.setHistory(historyArea.getText());
        deptInfo.setCurriculum(curriculumArea.getText());
        deptInfo.setCreditStructure(creditArea.getText());
        deptInfo.setLabInfo(labArea.getText());
        deptInfo.setSeminarInfo(seminarArea.getText());
        deptInfo.setLibraryResources(libraryArea.getText());
        deptInfo.setAchievements(achievementsArea.getText());
        
        dataManager.saveDepartmentInfo(deptInfo);
        JOptionPane.showMessageDialog(this, "Department information saved successfully!");
    }
    
    public void refreshData() {
        DepartmentInfo deptInfo = dataManager.loadDepartmentInfo();
        missionArea.setText(deptInfo.getMission());
        visionArea.setText(deptInfo.getVision());
        historyArea.setText(deptInfo.getHistory());
        curriculumArea.setText(deptInfo.getCurriculum());
        creditArea.setText(deptInfo.getCreditStructure());
        labArea.setText(deptInfo.getLabInfo());
        seminarArea.setText(deptInfo.getSeminarInfo());
        libraryArea.setText(deptInfo.getLibraryResources());
        achievementsArea.setText(deptInfo.getAchievements());
    }
    
    public void saveData() {
        saveDepartmentInfo();
    }
}

