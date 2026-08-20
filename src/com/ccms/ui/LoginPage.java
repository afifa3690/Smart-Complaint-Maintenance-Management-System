package com.ccms.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cbRole;
    private JButton btnLogin;

    public LoginPage() {
        setTitle("College Complaint Management System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(60, 141, 188));
        JLabel lblTitle = new JLabel("CCMS Login");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(lblTitle);
        add(headerPanel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Role:"));
        cbRole = new JComboBox<>(new String[]{"Admin", "Student", "Staff"});
        formPanel.add(cbRole);

        formPanel.add(new JLabel("Username (ID):"));
        txtUsername = new JTextField();
        formPanel.add(txtUsername);

        formPanel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        formPanel.add(txtPassword);

        formPanel.add(new JLabel("")); // Empty cell
        btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(40, 167, 69));
        btnLogin.setForeground(Color.WHITE);
        formPanel.add(btnLogin);

        add(formPanel, BorderLayout.CENTER);

        // Button Action
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String role = cbRole.getSelectedItem().toString();
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword()); // In a real app, use hashed passwords

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(LoginPage.this, "Please enter username and password.");
                    return;
                }

                // For simplicity, bypass actual DB check and assume username = user ID
                try {
                    int userId = Integer.parseInt(username);

                    if (role.equals("Student")) {
                        new StudentDashboard(userId).setVisible(true);
                        dispose();
                    } else if (role.equals("Admin") && username.equals("1") && password.equals("admin")) { // Hardcoded admin for demo
                        new AdminDashboard().setVisible(true);
                        dispose();
                    } else if (role.equals("Staff")) {
                        new StaffDashboard(userId).setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(LoginPage.this, "Invalid credentials or Role mismatch!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(LoginPage.this, "Username must be an Integer ID for this demo.");
                }
            }
        });
    }
}
