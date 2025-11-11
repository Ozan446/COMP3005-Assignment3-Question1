/**
 * COMP 3005 A - Database Management Systems | Fall 2025
 * Carleton University
 *
 * Assignment 3: Database Interaction with PostgreSQL and Application Programming
 * StudentDatabaseApp.java
 *
 * @author Ozan Kaya (Student Number: 101322055)
 * @version 2025.11.08
 */

import java.sql.*;
import java.util.Scanner;

/**
 * Student Database Application
 *
 * This application demonstrates CRUD operations on a PostgreSQL database
 * using JDBC. It manages student records with functions to retrieve, add,
 * update, and delete student information.
 *
 * @author Ozan Kaya (Student Number: 101322055)
 * @version 2025.11.08
 */
public class StudentDatabaseApp {

    // Database connection parameters
    private static final String URL = "jdbc:postgresql://localhost:5432/students_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "REPLACE_WITH_YOUR_PASSWORD";

    /**
     * Establishes and returns a connection to the PostgreSQL database
     * @return Connection object if successful, null otherwise
     */
    private static Connection connect() {
        try {
            // Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Establish connection to the database
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("Connection to database failed.");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Retrieves and displays all student records from the database
     * Displays student_id, first_name, last_name, email, and enrollment_date
     */
    public static void getAllStudents() {
        // SQL query to select all students
        String sql = "SELECT student_id, first_name, last_name, email, enrollment_date FROM students ORDER BY student_id";

        // Try-with-resources to ensure proper resource management
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n===== All Students =====");
            System.out.printf("%-5s %-15s %-15s %-30s %-15s%n",
                    "ID", "First Name", "Last Name", "Email", "Enrollment Date");
            System.out.println("─".repeat(85));

            // Iterate through result set and display each student
            while (rs.next()) {
                int studentId = rs.getInt("student_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");
                Date enrollmentDate = rs.getDate("enrollment_date");

                System.out.printf("%-5d %-15s %-15s %-30s %-15s%n",
                        studentId, firstName, lastName, email, enrollmentDate);
            }
            System.out.println("========================\n");

        } catch (SQLException e) {
            System.err.println("Error retrieving students from database.");
            e.printStackTrace();
        }
    }

    /**
     * Inserts a new student record into the database
     * Uses PreparedStatement to prevent SQL injection attacks
     *
     * @param firstName Student's first name
     * @param lastName Student's last name
     * @param email Student's email address (must be unique)
     * @param enrollmentDate Date of enrollment
     */
    public static void addStudent(String firstName, String lastName, String email, Date enrollmentDate) {
        // SQL INSERT statement with placeholders
        String sql = "INSERT INTO students (first_name, last_name, email, enrollment_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set parameters for the prepared statement
            pstmt.setString(1, firstName);
            pstmt.setString(2, lastName);
            pstmt.setString(3, email);
            pstmt.setDate(4, enrollmentDate);

            // Execute the insert operation
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✓ Student added successfully!");
                System.out.printf("  Name: %s %s, Email: %s%n", firstName, lastName, email);
            }

        } catch (SQLException e) {
            // Handle unique constraint violation (duplicate email)
            if (e.getSQLState().equals("23505")) {
                System.err.println("✗ Error: Email address already exists in the database.");
            } else {
                System.err.println("✗ Error adding student to database.");
                e.printStackTrace();
            }
        }
    }

    /**
     * Updates the email address of a student with the specified ID
     * Uses PreparedStatement for secure parameter binding
     *
     * @param studentId The ID of the student to update
     * @param newEmail The new email address
     */
    public static void updateStudentEmail(int studentId, String newEmail) {
        // SQL UPDATE statement with placeholders
        String sql = "UPDATE students SET email = ? WHERE student_id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set parameters for the prepared statement
            pstmt.setString(1, newEmail);
            pstmt.setInt(2, studentId);

            // Execute the update operation
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✓ Email updated successfully!");
                System.out.printf("  Student ID %d now has email: %s%n", studentId, newEmail);
            } else {
                System.out.printf("✗ No student found with ID: %d%n", studentId);
            }

        } catch (SQLException e) {
            // Handle unique constraint violation (duplicate email)
            if (e.getSQLState().equals("23505")) {
                System.err.println("✗ Error: Email address already exists in the database.");
            } else {
                System.err.println("✗ Error updating student email.");
                e.printStackTrace();
            }
        }
    }

    /**
     * Deletes a student record from the database
     *
     * @param studentId The ID of the student to delete
     */
    public static void deleteStudent(int studentId) {
        // SQL DELETE statement with placeholder
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set parameter for the prepared statement
            pstmt.setInt(1, studentId);

            // Execute the delete operation
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✓ Student deleted successfully!");
                System.out.printf("  Student ID %d has been removed from the database.%n", studentId);
            } else {
                System.out.printf("✗ No student found with ID: %d%n", studentId);
            }

        } catch (SQLException e) {
            System.err.println("✗ Error deleting student from database.");
            e.printStackTrace();
        }
    }

    /**
     * Displays the main menu for the application
     */
    private static void displayMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   Student Database Management System   ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. View all students");
        System.out.println("2. Add a new student");
        System.out.println("3. Update student email");
        System.out.println("4. Delete a student");
        System.out.println("5. Exit");
        System.out.print("\nEnter your choice (1-5): ");
    }

    /**
     * Main method - Entry point of the application
     * Provides an interactive menu for performing CRUD operations
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Connecting to database...");

        // Test database connection
        try (Connection conn = connect()) {
            if (conn != null) {
                System.out.println("✓ Connected to PostgreSQL database successfully!\n");
            } else {
                System.err.println("✗ Failed to connect to database. Please check your credentials.");
                return;
            }
        } catch (SQLException e) {
            System.err.println("✗ Database connection error.");
            e.printStackTrace();
            return;
        }

        // Main application loop
        while (running) {
            displayMenu();

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        // Display all students
                        getAllStudents();
                        break;

                    case 2:
                        // Add a new student
                        System.out.println("\n--- Add New Student ---");
                        System.out.print("Enter first name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Enter last name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();

                        System.out.print("Enter enrollment date (YYYY-MM-DD): ");
                        String dateStr = scanner.nextLine();
                        Date enrollmentDate = Date.valueOf(dateStr);

                        addStudent(firstName, lastName, email, enrollmentDate);
                        break;

                    case 3:
                        // Update student email
                        System.out.println("\n--- Update Student Email ---");
                        System.out.print("Enter student ID: ");
                        int updateId = scanner.nextInt();
                        scanner.nextLine(); // Consume newline

                        System.out.print("Enter new email: ");
                        String newEmail = scanner.nextLine();

                        updateStudentEmail(updateId, newEmail);
                        break;

                    case 4:
                        // Delete a student
                        System.out.println("\n--- Delete Student ---");
                        System.out.print("Enter student ID to delete: ");
                        int deleteId = scanner.nextInt();
                        scanner.nextLine(); // Consume newline

                        System.out.print("Are you sure? (yes/no): ");
                        String confirm = scanner.nextLine();

                        if (confirm.equalsIgnoreCase("yes")) {
                            deleteStudent(deleteId);
                        } else {
                            System.out.println("Delete operation cancelled.");
                        }
                        break;

                    case 5:
                        // Exit application
                        System.out.println("\nThank you for using Student Database Management System!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }

            } catch (Exception e) {
                System.err.println("Invalid input. Please try again.");
                scanner.nextLine(); // Clear invalid input
            }
        }

        scanner.close();
    }
}
