# Experiment 11: MySQL Database Connectivity using JDBC

## Aim
Write a Java program using JDBC to connect to a MySQL database and query records from a `students` table.

## Program Description
Loads `com.mysql.cj.jdbc.Driver` (configured via Maven `mysql-connector-j`), reads database credentials from environment variables (`DB_URL`, `DB_USER`, `DB_PASSWORD`) with interactive `Scanner` fallback if unset, executes `SELECT * FROM students`, and handles `SQLSyntaxErrorException`, `SQLException`, and `ClassNotFoundException`.

## Source Code & Configuration
- [`src/databaseconnection/mainprg11.java`](src/databaseconnection/mainprg11.java)
- [`pom.xml`](pom.xml) (configures `com.mysql:mysql-connector-j:9.1.0` and `exec-maven-plugin`)
- [`setup.sql`](setup.sql) (creates `college` database, `students` table, and sample records)

## Required Dependencies
- JDK 21+
- Apache Maven 3.9+ (automatically downloads `com.mysql:mysql-connector-j`)
- Running MySQL Server instance

## Database Initialization & Least-Privilege User
1. Initialize the `college` database and `students` table:
   ```bash
   sudo mysql < setup.sql
   ```
2. Create a dedicated least-privilege MySQL user (`SELECT` only on `college.students`):
   ```bash
   sudo mysql -e "CREATE USER IF NOT EXISTS 'oops_reader'@'localhost' IDENTIFIED BY '<YOUR_PASSWORD>'; GRANT SELECT ON college.students TO 'oops_reader'@'localhost'; FLUSH PRIVILEGES;"
   ```

## Compilation and Execution

### Using Maven (Recommended)
Create a local gitignored `.env` file inside `Exp11_JDBC/` (never commit credentials):
```bash
DB_URL=jdbc:mysql://localhost:3306/college
DB_USER=oops_reader
DB_PASSWORD=<YOUR_PASSWORD>
```
Load the environment variables and run with Maven:
```bash
set -a && . ./.env && set +a
mvn compile exec:java
```
If `DB_URL`, `DB_USER`, or `DB_PASSWORD` are not set in the environment, the program prompts for them interactively.

### Using Eclipse IDE
- **Maven import:** `File` → `Import...` → `Maven` → `Existing Maven Projects` → select `Exp11_JDBC` (m2e resolves `mysql-connector-j` automatically).
- **Plain Java import:** `File` → `Import...` → `General` → `Existing Projects into Workspace`, and add `mysql-connector-j` JAR to `Java Build Path`.

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
Command:
set -a && . ./.env && set +a && mvn -q compile exec:java

Output:
Database successfully connected
Name: Veerla Nikhil Siddharth
ID: 101
Dep: CSE
Name: Aarav Sharma
ID: 102
Dep: ECE
Name: Priya Nair
ID: 103
Dep: IT
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```
