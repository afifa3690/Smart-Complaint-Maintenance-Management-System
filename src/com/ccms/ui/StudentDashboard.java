package com.ccms.ui;

import com.ccms.dao.ComplaintDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentDashboard extends JFrame {

    private int studentId;
    private JTable table;
    private ComplaintDAO complaintDAO;

    public StudentDashboard(int studentId) {
        this.studentId = studentId;
        this.complaintDAO = new ComplaintDAO();

        setTitle("Student Dashboard - Student ID: " + studentId);
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(23, 162, 184));
        JLabel lblTitle = new JLabel("My Complaints");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(lblTitle);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });
        topPanel.add(btnLogout);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel (Table)
        table = new JTable();
        loadTableData();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom Panel (Raise Complaint)
        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Raise New Complaint"));

        bottomPanel.add(new JLabel("Category:"));
        JComboBox<String> cbCategory = new JComboBox<>(new String[]{"Infrastructure", "Academics", "Hostel", "Other"});
        bottomPanel.add(cbCategory);

        bottomPanel.add(new JLabel("Description:"));
        JTextField txtDesc = new JTextField(20);
        bottomPanel.add(txtDesc);

        JButton btnSubmit = new JButton("Submit Complaint");
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String category = cbCategory.getSelectedItem().toString();
                String desc = txtDesc.getText();
                if (desc.isEmpty()) {
                    JOptionPane.showMessageDialog(StudentDashboard.this, "Description cannot be empty!");
                    return;
                }

                if (complaintDAO.addComplaint(studentId, category, desc)) {
                    JOptionPane.showMessageDialog(StudentDashboard.this, "Complaint Registered Successfully!");
                    loadTableData();
                    txtDesc.setText("");
                } else {
                    JOptionPane.showMessageDialog(StudentDashboard.this, "Failed to register complaint.");
                }
            }
        });
        bottomPanel.add(btnSubmit);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadTableData() {
        DefaultTableModel model = complaintDAO.getComplaintsByStudent(studentId);
        table.setModel(model);
    }
}
