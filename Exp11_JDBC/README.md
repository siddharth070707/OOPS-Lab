# Experiment 11: MySQL Database Connectivity using JDBC

## Aim
Write a Java program using JDBC to connect to a MySQL database and query records from a `students` table.

## Program Description
Loads `com.mysql.cj.jdbc.Driver`, connects using user-provided JDBC URL, username, and password, queries `SELECT * FROM students`, and handles `SQLSyntaxErrorException`, `SQLException`, and `ClassNotFoundException`.

## Source Code
- [`src/databaseconnection/mainprg11.java`](src/databaseconnection/mainprg11.java)

## Required Dependencies
- Standard JDK (`java.sql.*`) + **MySQL Connector/J** (`mysql-connector-j`) at runtime + running MySQL server with a `students` table

## Compilation and Execution
```bash
javac -d bin src/databaseconnection/mainprg11.java
java -cp bin:/path/to/mysql-connector-j.jar databaseconnection.mainprg11
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
Input:
jdbc:mysql://localhost:3306/college
root
password

Output:
Enter Database URL: Enter Username: Enter Password: JDBC Driver not available.
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```

## Notes & Limitations
> **Note:** Compiles cleanly with standard JDK. Full database query execution requires `mysql-connector-j` on the runtime classpath and an active MySQL instance; running without the driver produces the caught `JDBC Driver not available.` output shown below.
