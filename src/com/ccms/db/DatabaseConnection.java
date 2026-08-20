package com.ccms.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.File;

public class DatabaseConnection {
    // Database connection details
    private static final String URL = "jdbc:sqlite:complaintdb.db";

    // Method to get connection
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load SQLite JDBC Driver
            Class.forName("org.sqlite.JDBC");
            
            boolean createTables = false;
            File dbFile = new File("complaintdb.db");
            if (!dbFile.exists()) {
                createTables = true; // DB does not exist, so we need to create schema
            }
            
            connection = DriverManager.getConnection(URL);
            
            if (createTables) {
                initializeDatabase(connection);
            }
            
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC Driver not found. Please ensure it is in your classpath.");
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
        return connection;
    }
    
    private static void initializeDatabase(Connection con) {
        System.out.println("Initializing new SQLite Database...");
        try (Statement stmt = con.createStatement()) {
            
            stmt.execute("CREATE TABLE IF NOT EXISTS Student (" +
                    "StudentID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "Name TEXT NOT NULL, " +
                    "Department TEXT, " +
                    "Phone TEXT)");
                    
            stmt.execute("CREATE TABLE IF NOT EXISTS Staff (" +
                    "StaffID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "Name TEXT NOT NULL, " +
                    "Role TEXT, " +
                    "Phone TEXT)");
                    
            stmt.execute("CREATE TABLE IF NOT EXISTS Complaint (" +
                    "ComplaintID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "StudentID INTEGER, " +
                    "Category TEXT, " +
                    "Description TEXT, " +
                    "Status TEXT DEFAULT 'Pending', " +
                    "Date DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (StudentID) REFERENCES Student(StudentID) ON DELETE CASCADE)");
                    
            stmt.execute("CREATE TABLE IF NOT EXISTS Assignment (" +
                    "AssignmentID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "ComplaintID INTEGER, " +
                    "StaffID INTEGER, " +
                    "AssignedDate DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (ComplaintID) REFERENCES Complaint(ComplaintID) ON DELETE CASCADE, " +
                    "FOREIGN KEY (StaffID) REFERENCES Staff(StaffID) ON DELETE CASCADE)");
                    
            stmt.execute("CREATE TABLE IF NOT EXISTS Status_History (" +
                    "StatusID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "ComplaintID INTEGER, " +
                    "Status TEXT, " +
                    "UpdatedTime DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (ComplaintID) REFERENCES Complaint(ComplaintID) ON DELETE CASCADE)");
                    
            // SQLite Trigger
            stmt.execute("CREATE TRIGGER IF NOT EXISTS trg_Status_Update " +
                    "AFTER UPDATE OF Status ON Complaint " +
                    "FOR EACH ROW " +
                    "WHEN OLD.Status != NEW.Status " +
                    "BEGIN " +
                    "INSERT INTO Status_History (ComplaintID, Status) VALUES (NEW.ComplaintID, NEW.Status); " +
                    "END;");
                    
            // Insert Dummy Data
            stmt.execute("INSERT INTO Student (Name, Department, Phone) VALUES ('Alice', 'Computer Science', '1234567890')");
            stmt.execute("INSERT INTO Student (Name, Department, Phone) VALUES ('Bob', 'Mechanical', '0987654321')");
            
            stmt.execute("INSERT INTO Staff (Name, Role, Phone) VALUES ('Mr. Smith', 'IT Support', '1112223333')");
            stmt.execute("INSERT INTO Staff (Name, Role, Phone) VALUES ('Ms. Johnson', 'Maintenance', '4445556666')");
            
            System.out.println("Database Initialized Successfully!");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
