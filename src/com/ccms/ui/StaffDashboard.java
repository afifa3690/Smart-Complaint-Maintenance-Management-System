package com.ccms.ui;

import com.ccms.dao.ComplaintDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StaffDashboard extends JFrame {

    private int staffId;
    private JTable table;
    private ComplaintDAO complaintDAO;

    public StaffDashboard(int staffId) {
        this.staffId = staffId;
        this.complaintDAO = new ComplaintDAO();

        setTitle("Staff Dashboard - Staff ID: " + staffId);
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(255, 193, 7)); // Warning Yellow
        JLabel lblTitle = new JLabel("Assigned Complaints");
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
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Update Complaint Status"));

        bottomPanel.add(new JLabel("Complaint ID:"));
        JTextField txtCompId = new JTextField(5);
        bottomPanel.add(txtCompId);

        bottomPanel.add(new JLabel("New Status:"));
        JComboBox<String> cbStatus = new JComboBox<>(new String[]{"In Progress", "Resolved"});
        bottomPanel.add(cbStatus);

        JButton btnUpdateStatus = new JButton("Update Status");
        btnUpdateStatus.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(txtCompId.getText());
                String status = cbStatus.getSelectedItem().toString();
                if (complaintDAO.updateComplaintStatus(cid, status)) {
                    JOptionPane.showMessageDialog(this, "Status Updated Successfully!");
                    loadTableData(); // refresh
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update status.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Complaint ID.");
            }
        });
        bottomPanel.add(btnUpdateStatus);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadTableData() {
        DefaultTableModel model = complaintDAO.getAssignedComplaints(staffId);
        table.setModel(model);
    }
}
