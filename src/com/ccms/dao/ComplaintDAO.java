package com.ccms.dao;

import com.ccms.db.DatabaseConnection;

import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ComplaintDAO {

    // Add a new complaint
    public boolean addComplaint(int studentId, String category, String description) {
        String query = "INSERT INTO Complaint (StudentID, Category, Description, Status) VALUES (?, ?, ?, 'Pending')";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {
             
            stmt.setInt(1, studentId);
            stmt.setString(2, category);
            stmt.setString(3, description);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // View complaints for a specific student
    public DefaultTableModel getComplaintsByStudent(int studentId) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Complaint ID", "Category", "Description", "Status", "Date"}, 0);
        String query = "SELECT ComplaintID, Category, Description, Status, Date FROM Complaint WHERE StudentID = ?";
        
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {
             
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("ComplaintID"),
                        rs.getString("Category"),
                        rs.getString("Description"),
                        rs.getString("Status"),
                        rs.getString("Date")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return model;
    }

    // View all complaints (for Admin)
    public DefaultTableModel getAllComplaints() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Student ID", "Category", "Description", "Status", "Date"}, 0);
        String query = "SELECT * FROM Complaint";
        
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("ComplaintID"),
                        rs.getInt("StudentID"),
                        rs.getString("Category"),
                        rs.getString("Description"),
                        rs.getString("Status"),
                        rs.getString("Date")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return model;
    }

    // Update Complaint Status (triggers Status_History insertion automatically)
    public boolean updateComplaintStatus(int complaintId, String status) {
        String query = "UPDATE Complaint SET Status = ? WHERE ComplaintID = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {
             
            stmt.setString(1, status);
            stmt.setInt(2, complaintId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete a complaint
    public boolean deleteComplaint(int complaintId) {
        String query = "DELETE FROM Complaint WHERE ComplaintID = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {
             
            stmt.setInt(1, complaintId);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Assign complaint to staff
    public boolean assignStaff(int complaintId, int staffId) {
        String query = "INSERT INTO Assignment (ComplaintID, StaffID) VALUES (?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {
             
            stmt.setInt(1, complaintId);
            stmt.setInt(2, staffId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // View assigned complaints for staff
    public DefaultTableModel getAssignedComplaints(int staffId) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Complaint ID", "Category", "Description", "Status", "Date"}, 0);
        String query = "SELECT c.ComplaintID, c.Category, c.Description, c.Status, c.Date FROM Complaint c JOIN Assignment a ON c.ComplaintID = a.ComplaintID WHERE a.StaffID = ?";
        
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {
             
            stmt.setInt(1, staffId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("ComplaintID"),
                        rs.getString("Category"),
                        rs.getString("Description"),
                        rs.getString("Status"),
                        rs.getString("Date")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return model;
    }
}
