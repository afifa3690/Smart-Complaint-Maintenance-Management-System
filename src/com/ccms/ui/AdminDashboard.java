package com.ccms.ui;

import com.ccms.dao.ComplaintDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private JTable table;
    private ComplaintDAO complaintDAO;

    public AdminDashboard() {
        this.complaintDAO = new ComplaintDAO();

        setTitle("Admin Dashboard - College Complaint Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(220, 53, 69));
        JLabel lblTitle = new JLabel("All Complaints");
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

        // Bottom Panel (Actions)
        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Admin Actions"));

        bottomPanel.add(new JLabel("Complaint ID:"));
        JTextField txtCompId = new JTextField(5);
        bottomPanel.add(txtCompId);

        bottomPanel.add(new JLabel("New Status:"));
        JComboBox<String> cbStatus = new JComboBox<>(new String[]{"Pending", "In Progress", "Resolved", "Rejected"});
        bottomPanel.add(cbStatus);

        JButton btnUpdateStatus = new JButton("Update Status");
        btnUpdateStatus.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(txtCompId.getText());
                String status = cbStatus.getSelectedItem().toString();
                if (complaintDAO.updateComplaintStatus(cid, status)) {
                    JOptionPane.showMessageDialog(this, "Status Updated Successfully!");
                    loadTableData();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update status.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Complaint ID.");
            }
        });
        bottomPanel.add(btnUpdateStatus);

        bottomPanel.add(new JLabel(" | Staff ID:"));
        JTextField txtStaffId = new JTextField(5);
        bottomPanel.add(txtStaffId);

        JButton btnAssign = new JButton("Assign Staff");
        btnAssign.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(txtCompId.getText());
                int sid = Integer.parseInt(txtStaffId.getText());
                if (complaintDAO.assignStaff(cid, sid)) {
                    JOptionPane.showMessageDialog(this, "Staff Assigned Successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to assign staff.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID.");
            }
        });
        bottomPanel.add(btnAssign);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBackground(Color.RED);
        btnDelete.setForeground(Color.WHITE);
        btnDelete.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(txtCompId.getText());
                if (complaintDAO.deleteComplaint(cid)) {
                    JOptionPane.showMessageDialog(this, "Complaint Deleted.");
                    loadTableData();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete.");
                }
            } catch (NumberFormatException ex) {
                 JOptionPane.showMessageDialog(this, "Invalid ID.");
            }
        });
        bottomPanel.add(btnDelete);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadTableData() {
        DefaultTableModel model = complaintDAO.getAllComplaints();
        table.setModel(model);
    }
}
