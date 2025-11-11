# Student Database Management System

**Course:** COMP 3005 A - Database Management Systems\  
**Assignment:** Assignment 3 - Database Interaction with PostgreSQL and Application Programming\  
**Author:** Ozan Kaya \
**Student ID:** 101322055

## Project Overview

This project demonstrates a Java application that performs CRUD (Create, Read, Update, Delete) operations on a PostgreSQL database. The application manages student records including student ID, name, email, and enrollment date.

## Video Demonstration

**Video Link:** https://youtu.be/m0fR8I1Tjmo

*The video demonstrates:*
- Database setup in pgAdmin
- Execution of all CRUD operations
- Verification of changes in pgAdmin

## Features

The application implements the following functions:

1. **getAllStudents()** - Retrieves and displays all student records
2. **addStudent()** - Inserts a new student into the database
3. **updateStudentEmail()** - Updates a student's email address
4. **deleteStudent()** - Removes a student record from the database

## Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK)** - Version 8 or higher
  - Download from: https://www.oracle.com/java/technologies/downloads/
- **PostgreSQL** - Version 12 or higher
  - Download from: https://www.postgresql.org/download/
- **pgAdmin** (Optional, for database management)
  - Usually included with PostgreSQL installation
- **PostgreSQL JDBC Driver**
  - Download from: https://jdbc.postgresql.org/download/

## Project Structure

```
COMP3005-Assignment3-Question1/
│
├── database_scripts/
│   └── database_setup.sql          # SQL script to create and populate the database
│
├── src/
│   └── StudentDatabaseApp.java     # Main Java application
│
├── lib/
│   └── postgresql-42.7.1.jar       # PostgreSQL JDBC driver (download separately)
│
└── README.md                        # This file
```

## Database Setup

### Step 1: Create the Database

1. Open pgAdmin or use psql command line
2. Create a new database named `students_db`:

```sql
CREATE DATABASE students_db;
```

### Step 2: Run the Setup Script

1. Connect to the `students_db` database
2. Execute the `database_setup.sql` script located in the `database_scripts/` folder
3. This will:
   - Create the `students` table with proper constraints
   - Insert the initial three student records
   - Verify the data insertion

**Alternatively, using psql command line:**

```bash
psql -U postgres -d students_db -f database_scripts/database_setup.sql
```

### Step 3: Verify Database Setup

Run this query in pgAdmin to verify:

```sql
SELECT * FROM students;
```

You should see three initial student records.

## Application Setup

### Step 1: Download PostgreSQL JDBC Driver

1. Download the PostgreSQL JDBC driver from: https://jdbc.postgresql.org/download/
2. Place the `.jar` file in the `lib/` folder
3. Recommended version: postgresql-42.7.1.jar or later

### Step 2: Configure Database Credentials

Edit the `StudentDatabaseApp.java` file and update the following constants with your PostgreSQL credentials:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/students_db";
private static final String USER = "postgres";  // Your PostgreSQL username
private static final String PASSWORD = "your_password_here";  // Your PostgreSQL password
```

**Important:** Replace `your_password_here` with your actual PostgreSQL password.

## Compilation and Execution

### Option 1: Using Command Line

#### Compile the Application

```bash
# Navigate to the project directory
cd COMP3005_Assignment3

# Compile the Java file with the JDBC driver in classpath
javac -cp "lib/postgresql-42.7.1.jar" src/StudentDatabaseApp.java -d bin/
```

#### Run the Application

**Windows:**
```bash
java -cp "bin;lib/postgresql-42.7.1.jar" StudentDatabaseApp
```

**macOS/Linux:**
```bash
java -cp "bin:lib/postgresql-42.7.1.jar" StudentDatabaseApp
```

### Option 2: Using an IDE (IntelliJ IDEA)

#### IntelliJ IDEA:

1. Open IntelliJ IDEA and select "Open Project"
2. Navigate to the project folder and open it
3. Right-click on the project → "Open Module Settings" → "Libraries"
4. Click "+" and add the PostgreSQL JDBC driver JAR file from the `lib/` folder
5. Right-click on `StudentDatabaseApp.java` → "Run"

## Using the Application

Once the application starts, you'll see an interactive menu:

```
╔════════════════════════════════════════╗
║   Student Database Management System   ║
╚════════════════════════════════════════╝
1. View all students
2. Add a new student
3. Update student email
4. Delete a student
5. Exit

Enter your choice (1-5):
```

### Example Usage:

#### 1. View All Students
- Select option `1`
- Displays all student records in a formatted table

#### 2. Add a New Student
- Select option `2`
- Enter the student's first name, last name, email, and enrollment date (YYYY-MM-DD format)
- Example:
  ```
  Enter first name: Alice
  Enter last name: Johnson
  Enter email: alice.johnson@example.com
  Enter enrollment date (YYYY-MM-DD): 2023-09-15
  ```

#### 3. Update Student Email
- Select option `3`
- Enter the student ID and the new email address
- Example:
  ```
  Enter student ID: 1
  Enter new email: john.newemail@example.com
  ```

#### 4. Delete a Student
- Select option `4`
- Enter the student ID to delete
- Confirm the deletion by typing `yes`

#### 5. Exit
- Select option `5` to close the application

## Database Schema

### Students Table

| Column Name      | Data Type | Constraints                    |
|------------------|-----------|--------------------------------|
| student_id       | INTEGER   | PRIMARY KEY, AUTO INCREMENT    |
| first_name       | TEXT      | NOT NULL                       |
| last_name        | TEXT      | NOT NULL                       |
| email            | TEXT      | NOT NULL, UNIQUE               |
| enrollment_date  | DATE      |                                |

## Code Features

### Security Features
- **PreparedStatement Usage:** All SQL queries use PreparedStatements to prevent SQL injection attacks
- **Error Handling:** Comprehensive try-catch blocks for database operations
- **Resource Management:** Try-with-resources ensures proper connection, statement, and result set cleanup

### Best Practices
- **Modular Design:** Each CRUD operation is implemented as a separate method
- **Clear Comments:** Extensive JavaDoc comments explain each method's purpose
- **User-Friendly Interface:** Interactive menu with clear prompts and formatted output
- **Input Validation:** Handles invalid inputs gracefully

## Common Issues and Troubleshooting

### Issue 1: "Connection refused"
- **Solution:** Ensure PostgreSQL server is running
- Check if the port number (default: 5432) is correct
- Verify firewall settings

### Issue 2: "Authentication failed"
- **Solution:** Verify your PostgreSQL username and password in the code
- Ensure the user has proper permissions on the database

### Issue 3: "ClassNotFoundException: org.postgresql.Driver"
- **Solution:** Ensure the PostgreSQL JDBC driver JAR is in the classpath
- Verify the JAR file path in your compile and run commands

### Issue 4: "Database 'students_db' does not exist"
- **Solution:** Create the database using pgAdmin or psql:
  ```sql
  CREATE DATABASE students_db;
  ```

### Issue 5: "Relation 'students' does not exist"
- **Solution:** Run the `database_setup.sql` script to create the table

## Technologies Used

- **Programming Language:** Java (JDK 8+)
- **Database:** PostgreSQL 12+
- **JDBC Driver:** PostgreSQL JDBC Driver 42.7.1
- **Database Tool:** pgAdmin 4

## Additional Notes

- The application uses SERIAL data type for auto-incrementing student_id
- Email uniqueness is enforced at the database level
- All database connections are properly closed to prevent resource leaks
- The application provides immediate feedback for all operations

## References

- PostgreSQL Documentation: https://www.postgresql.org/docs/
- JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/
- Course Lecture Materials: COMP3005 Lecture 12 - Application Development

## Contact

For questions or issues regarding this submission, please contact:
- **Name:** Ozan Kaya
- **Email:** OzanKaya@cmail.carleton.ca
- **Student ID:** 101322055

---

**Date Submitted:** 2025-11-10
**Course:** COMP 3005 A - Database Management Systems  
**Instructor:** Abdelghny Orogat - Carleton University
