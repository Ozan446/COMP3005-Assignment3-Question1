-- COMP 3005 A - Database Management Systems | Fall 2025
-- Carleton University

-- Database Setup Script for Student Management System
-- Author: Ozan Kaya (Student Number: 101322055)

-- Drop table if it exists (for clean setup)
DROP TABLE IF EXISTS students;

-- Create the students table with proper constraints
CREATE TABLE students (
    student_id SERIAL PRIMARY KEY,           -- Auto-incrementing primary key
    first_name TEXT NOT NULL,                -- Student's first name (required)
    last_name TEXT NOT NULL,                 -- Student's last name (required)
    email TEXT NOT NULL UNIQUE,              -- Unique email address (required)
    enrollment_date DATE                     -- Date of enrollment
);

-- Insert initial data into the students table
INSERT INTO students (first_name, last_name, email, enrollment_date) VALUES
    ('John', 'Doe', 'john.doe@example.com', '2023-09-01'),
    ('Jane', 'Smith', 'jane.smith@example.com', '2023-09-01'),
    ('Jim', 'Beam', 'jim.beam@example.com', '2023-09-02');

-- View all students to verify the data was inserted correctly
SELECT * FROM students;
