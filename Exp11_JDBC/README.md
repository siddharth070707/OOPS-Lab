# Exp 11 - MySQL database connectivity using JDBC

## Program

```java
package databaseconnection;

import java.sql.*;
import java.util.Scanner;

public class mainprg11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = System.getenv("DB_URL");
        if (url == null || url.trim().isEmpty()) {
            System.out.print("Enter Database URL: ");
            url = sc.nextLine().trim();
        } else {
            url = url.trim();
        }

        String user = System.getenv("DB_USER");
        if (user == null || user.trim().isEmpty()) {
            System.out.print("Enter Username: ");
            user = sc.nextLine().trim();
        } else {
            user = user.trim();
        }

        String pass = System.getenv("DB_PASSWORD");
        if (pass == null) {
            System.out.print("Enter Password: ");
            pass = sc.nextLine();
        }

        String query = "SELECT * FROM students";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("\nDatabase successfully connected");
            Statement stmt = con.createStatement();

            try {
                ResultSet rs = stmt.executeQuery(query);
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Dep: " + rs.getString("department"));
                }
                if (!found) {
                    System.out.println("No records found.");
                }
                rs.close();
            } catch (SQLSyntaxErrorException e) {
                if (e.getErrorCode() == 1146) {
                    System.out.println("Table does not exist.");
                } else {
                    System.out.println("SQLSyntaxErrorException: " + e.getMessage());
                }
            } catch (SQLException e) {
                System.out.println(e.getClass().getName());
                System.out.println(e.getMessage());
            } finally {
                stmt.close();
                con.close();
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Access denied")) {
                if (!user.equals("root")) {
                    System.out.println("Invalid username.");
                } else {
                    System.out.println("Incorrect password.");
                }
            } else if (e.getMessage().contains("Unknown database")) {
                System.out.println("Invalid database name.");
            } else {
                System.out.println("Database connection failed: " + e.getMessage());
            }
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not available.");
        }

        System.out.println("***********************");
        System.out.println("Veerla Nikhil Siddharth");
        System.out.println("2117250020503");
        System.out.println("***********************");
        sc.close();
    }
}
```

## Output

### Test Case 1: Valid connection and SELECT * FROM students via env vars

- **Input:** `DB_URL=jdbc:mysql://localhost:3306/college, DB_USER=oops_reader, DB_PASSWORD=***`
- **Expected Output:** Database successfully connected + 3 student records (101, 102, 103)
- **Status:** PASS

**Actual Output:**
```text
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

### Test Case 2: Interactive Scanner input fallback when env vars unset

- **Input:** `stdin: jdbc:mysql://localhost:3306/college | oops_reader | ***`
- **Expected Output:** Prompts for URL/Username/Password, connects, prints 3 records
- **Status:** PASS

**Actual Output:**
```text
Enter Database URL: Enter Username: Enter Password: 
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

### Test Case 3: Whitespace-padded DB_URL boundary

- **Input:** `DB_URL="  jdbc:mysql://localhost:3306/college  ", DB_USER=oops_reader, DB_PASSWORD=***`
- **Expected Output:** Trims URL and retrieves 3 student records
- **Status:** PASS

**Actual Output:**
```text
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

### Test Case 4: Whitespace-padded DB_USER boundary

- **Input:** `DB_URL=jdbc:mysql://localhost:3306/college, DB_USER="  oops_reader  ", DB_PASSWORD=***`
- **Expected Output:** Trims username and retrieves 3 student records
- **Status:** PASS

**Actual Output:**
```text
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

### Test Case 5: JDBC URL with connection options

- **Input:** `DB_URL=jdbc:mysql://localhost:3306/college?useSSL=false&allowPublicKeyRetrieval=true, DB_USER=oops_reader, DB_PASSWORD=***`
- **Expected Output:** Connects with JDBC query parameters and retrieves 3 records
- **Status:** PASS

**Actual Output:**
```text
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

### Test Case 6: Unauthorized or nonexistent database

- **Input:** `DB_URL=jdbc:mysql://localhost:3306/nonexistent_db, DB_USER=oops_reader, DB_PASSWORD=***`
- **Expected Output:** Handles Access denied SQLException cleanly
- **Status:** PASS

**Actual Output:**
```text
Invalid username.
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```

### Test Case 7: Invalid password for non-root user

- **Input:** `DB_URL=jdbc:mysql://localhost:3306/college, DB_USER=oops_reader, DB_PASSWORD=***`
- **Expected Output:** Handles Access denied exception (Invalid username.)
- **Status:** PASS

**Actual Output:**
```text
Invalid username.
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```

### Test Case 8: Invalid password for root user

- **Input:** `DB_URL=jdbc:mysql://localhost:3306/college, DB_USER=root, DB_PASSWORD=***`
- **Expected Output:** Handles Access denied exception (Incorrect password.)
- **Status:** PASS

**Actual Output:**
```text
Incorrect password.
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```

### Test Case 9: Unreachable MySQL server port (3399)

- **Input:** `DB_URL=jdbc:mysql://localhost:3399/college, DB_USER=oops_reader, DB_PASSWORD=***`
- **Expected Output:** Database connection failed: Communications link failure
- **Status:** PASS

**Actual Output:**
```text
Database connection failed: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```

### Test Case 10: Missing JDBC driver on classpath

- **Input:** `Classpath without mysql-connector-j.jar`
- **Expected Output:** JDBC Driver not available.
- **Status:** PASS

**Actual Output:**
```text
JDBC Driver not available.
***********************
Veerla Nikhil Siddharth
2117250020503
***********************
```

## How to Run

- Eclipse: Import via **File -> Import -> Maven -> Existing Maven Projects** (resolves `mysql-connector-j` from `pom.xml`).
- Initialize MySQL using [`setup.sql`](setup.sql) and place `DB_URL`, `DB_USER`, `DB_PASSWORD` in a local gitignored `.env` file.

```bash
sudo mysql < setup.sql
set -a && . ./.env && set +a
mvn compile exec:java
```
