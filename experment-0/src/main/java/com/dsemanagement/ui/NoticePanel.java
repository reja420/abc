package com.dsemanagement.ui;

import com.dsemanagement.model.Notice;
import com.dsemanagement.util.DataManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class NoticePanel extends JPanel {
    private DataManager dataManager;
    private DefaultListModel<Notice> noticeListModel;
    private JList<Notice> noticeList;
    private JTextArea contentArea;
    private JTextField titleField;
    private JComboBox<String> categoryCombo;
    private JCheckBox importantCheckBox;
    
    public NoticePanel(DataManager dataManager) {
        this.dataManager = dataManager;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(new Color(245, 245, 250));
        
        // Left panel - Notice list
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(new TitledBorder("Notices & Announcements"));
        leftPanel.setBackground(Color.WHITE);
        
        noticeListModel = new DefaultListModel<>();
        noticeList = new JList<>(noticeListModel);
        noticeList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        noticeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        noticeList.setCellRenderer(new NoticeListCellRenderer());
        noticeList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displayNoticeDetails();
            }
        });
        
        JScrollPane listScroll = new JScrollPane(noticeList);
        listScroll.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JPanel listButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        listButtonPanel.setBackground(Color.WHITE);
        
        JButton addButton = createButton("Add Notice", new Color(70, 130, 180));
        addButton.addActionListener(e -> showAddNoticeDialog());
        
        JButton deleteButton = createButton("Delete", new Color(220, 20, 60));
        deleteButton.addActionListener(e -> deleteNotice());
        
        listButtonPanel.add(addButton);
        listButtonPanel.add(deleteButton);
        
        leftPanel.add(listScroll, BorderLayout.CENTER);
        leftPanel.add(listButtonPanel, BorderLayout.SOUTH);
        
        // Right panel - Notice details
        JPanel rightPanel = createDetailsPanel();
        
        // Split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(400);
        splitPane.setResizeWeight(0.4);
        
        add(splitPane, BorderLayout.CENTER);
    }
    
    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Notice Details"));
        panel.setBackground(Color.WHITE);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        titleField = new JTextField(30);
        formPanel.add(titleField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        String[] categories = {"Official", "Important", "Class Cancellation", "Exam", "Event", "Workshop"};
        categoryCombo = new JComboBox<>(categories);
        formPanel.add(categoryCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Important:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        importantCheckBox = new JCheckBox("Mark as Important");
        formPanel.add(importantCheckBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        formPanel.add(new JLabel("Content:"), gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        contentArea = new JTextArea(15, 30);
        contentArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(contentArea), gbc);
        
        JButton saveButton = createButton("Save Changes", new Color(70, 130, 180));
        saveButton.addActionListener(e -> saveNoticeDetails());
        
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
        button.setPreferredSize(new Dimension(120, 30));
        return button;
    }
    
    private void displayNoticeDetails() {
        Notice selected = noticeList.getSelectedValue();
        if (selected != null) {
            titleField.setText(selected.getTitle());
            contentArea.setText(selected.getContent());
            categoryCombo.setSelectedItem(selected.getCategory());
            importantCheckBox.setSelected(selected.isImportant());
        }
    }
    
    private void showAddNoticeDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Notice", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField title = new JTextField(30);
        String[] categories = {"Official", "Important", "Class Cancellation", "Exam", "Event", "Workshop"};
        JComboBox<String> category = new JComboBox<>(categories);
        JCheckBox important = new JCheckBox("Mark as Important");
        JTextArea content = new JTextArea(10, 30);
        content.setLineWrap(true);
        content.setWrapStyleWord(true);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(title, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(category, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel(""), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(important, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("Content:"), gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(content), gbc);
        
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> {
            if (title.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please enter a title!");
                return;
            }
            
            String noticeId = "NOTICE_" + System.currentTimeMillis();
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            Notice notice = new Notice(noticeId, title.getText(), content.getText(),
                    date, (String) category.getSelectedItem(), important.isSelected(), "Admin");
            noticeListModel.addElement(notice);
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
    
    private void saveNoticeDetails() {
        Notice selected = noticeList.getSelectedValue();
        if (selected != null) {
            selected.setTitle(titleField.getText());
            selected.setContent(contentArea.getText());
            selected.setCategory((String) categoryCombo.getSelectedItem());
            selected.setImportant(importantCheckBox.isSelected());
            
            noticeList.repaint();
            saveData();
            JOptionPane.showMessageDialog(this, "Notice saved successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a notice to edit!");
        }
    }
    
    private void deleteNotice() {
        int index = noticeList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select a notice to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this notice?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            noticeListModel.remove(index);
            saveData();
        }
    }
    
    // Custom cell renderer for notices
    private class NoticeListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            Notice notice = (Notice) value;
            String text = "<html><b>" + notice.getTitle() + "</b><br>" +
                         "<font size='-1' color='gray'>" + notice.getDate() + " - " + 
                         notice.getCategory() + "</font></html>";
            
            setText(text);
            
            if (notice.isImportant()) {
                setBackground(isSelected ? new Color(255, 200, 200) : new Color(255, 240, 240));
            } else {
                setBackground(isSelected ? new Color(200, 220, 255) : Color.WHITE);
            }
            
            return this;
        }
    }
    
    public void refreshData() {
        noticeListModel.clear();
        List<Notice> notices = dataManager.loadNotices();
        for (Notice notice : notices) {
            noticeListModel.addElement(notice);
        }
    }
    
    public void saveData() {
        List<Notice> notices = new java.util.ArrayList<>();
        for (int i = 0; i < noticeListModel.size(); i++) {
            notices.add(noticeListModel.getElementAt(i));
        }
        dataManager.saveNotices(notices);
    }
}

