# College Complaint Management System

This is a simple, zero-installation Java Swing Desktop Application for managing college complaints, designed to be beginner-friendly.

## Features
- **Zero Installation**: Uses an embedded SQLite database. No need to install MySQL Workbench or set up servers.
- **1-Click Execution**: Double-click `run.bat` and the application will download its own dependencies, compile, and run instantly.
- **Role-based Login**: Admin, Student, and Staff interfaces.
- **Automated Logging**: Uses SQL triggers to automatically track status history.

## How to Run (Takes 10 Seconds)

1. Ensure you have **Java (JDK)** installed on your computer.
2. Open the `d:\COMPLAINT MANAGEMENT SYSTEM` folder.
3. Double-click the **`run.bat`** file.
4. *That's it!* The script will automatically download the SQLite driver, compile the Java code, create the database file (`complaintdb.db`) with dummy data, and launch the application.

## Demo Login Credentials

For testing the application, use the following:
- **Admin**: Role = Admin | Username = 1 | Password = admin
- **Student**: Role = Student | Username = 1 (Alice) or 2 (Bob) | Password = (anything)
- **Staff**: Role = Staff | Username = 1 (Mr. Smith) or 2 (Ms. Johnson) | Password = (anything)
