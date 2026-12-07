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

### Output 1 (Valid Database Connection & Query)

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

### Output 2 (Invalid Database Error Case)

```text
Command:
DB_URL="jdbc:mysql://localhost:3306/nonexistent_db" mvn -q exec:java

Output:
Invalid username.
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
