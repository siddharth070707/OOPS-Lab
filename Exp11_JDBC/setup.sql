CREATE DATABASE IF NOT EXISTS college;
USE college;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL
);

INSERT INTO students (id, name, department) VALUES
    (101, 'Veerla Nikhil Siddharth', 'CSE'),
    (102, 'Aarav Sharma', 'ECE'),
    (103, 'Priya Nair', 'IT')
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    department = VALUES(department);
