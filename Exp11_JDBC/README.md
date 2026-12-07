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

## Database Initialization
Initialize the `college` database and `students` table before running:
```bash
mysql -u root -p < setup.sql
```

## Compilation and Execution

### Using Maven (Recommended)
```bash
export DB_URL="jdbc:mysql://localhost:3306/college"
export DB_USER="root"
export DB_PASSWORD="your_password"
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
DB_URL="jdbc:mysql://localhost:3306/college" DB_USER="root" DB_PASSWORD="***" mvn -q compile exec:java

Output:
Database connection failed: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```

## Notes & Limitations
> **Note:** Maven successfully resolved `mysql-connector-j` and loaded `com.mysql.cj.jdbc.Driver`, confirming driver configuration and environment variable support. Because no MySQL Server daemon is installed or running on the verification host (`localhost:3306`), live SQL row retrieval from `setup.sql` could not be executed in this environment and resulted in the captured `Communications link failure`.
