package com.dsemanagement;

import com.dsemanagement.model.*;
import com.dsemanagement.util.DataManager;
import com.dsemanagement.ui.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class DSEManagementSystem extends JFrame {
    private DataManager dataManager;
    private JTabbedPane tabbedPane;
    
    // UI Components
    private FacultyPanel facultyPanel;
    private AcademicResourcePanel academicResourcePanel;
    private DepartmentOperationPanel departmentOperationPanel;
    private NoticePanel noticePanel;
    private StudentPanel studentPanel;
    
    public DSEManagementSystem() {
        dataManager = new DataManager();
        initializeUI();
        loadData();
    }
    
    private void initializeUI() {
        setTitle("DSE Management System - Department of Data Science & Engineering");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Handle window closing
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveData();
                System.exit(0);
            }
        });
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 250));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Tabbed pane for modules
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabbedPane.setBackground(new Color(245, 245, 250));
        
        // Initialize panels
        facultyPanel = new FacultyPanel(dataManager);
        academicResourcePanel = new AcademicResourcePanel(dataManager);
        departmentOperationPanel = new DepartmentOperationPanel(dataManager);
        noticePanel = new NoticePanel(dataManager);
        studentPanel = new StudentPanel(dataManager);
        
        // Add tabs
        tabbedPane.addTab("Student Information", new ImageIcon(), studentPanel, "View and manage student records");
        tabbedPane.addTab("Faculty Information", new ImageIcon(), facultyPanel, "View and manage faculty profiles");
        tabbedPane.addTab("Academic Resources", new ImageIcon(), academicResourcePanel, "Access course materials and schedules");
        tabbedPane.addTab("Department Operations", new ImageIcon(), departmentOperationPanel, "Department information and operations");
        tabbedPane.addTab("Notices & Announcements", new ImageIcon(), noticePanel, "View and manage notices");
        
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = new JLabel("DSE Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Department of Data Science & Engineering");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(230, 230, 230));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        
        return headerPanel;
    }
    
    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(new Color(240, 240, 240));
        footerPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        JLabel footerLabel = new JLabel("© 2024 DSE Management System | Project Team - DSEM");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setForeground(new Color(100, 100, 100));
        
        footerPanel.add(footerLabel);
        
        return footerPanel;
    }
    
    private void loadData() {
        // Data will be loaded by individual panels
        SwingUtilities.invokeLater(() -> {
            studentPanel.refreshData();
            facultyPanel.refreshData();
            academicResourcePanel.refreshData();
            departmentOperationPanel.refreshData();
            noticePanel.refreshData();
        });
    }
    
    private void saveData() {
        studentPanel.saveData();
        facultyPanel.saveData();
        academicResourcePanel.saveData();
        departmentOperationPanel.saveData();
        noticePanel.saveData();
    }
    
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new DSEManagementSystem().setVisible(true);
        });
    }
}

