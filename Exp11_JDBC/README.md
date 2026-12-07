# Exp 11 - MySQL Database Connectivity using JDBC

Connects to a MySQL database via JDBC (`com.mysql.cj.jdbc.Driver`) and queries the `students` table with SQL error handling.

## Files
- [`src/databaseconnection/mainprg11.java`](src/databaseconnection/mainprg11.java)

## Compile & Run

```bash
javac -d out src/databaseconnection/mainprg11.java
java -cp out:/path/to/mysql-connector-j.jar databaseconnection.mainprg11
```

> **Note:** Requires MySQL Connector/J (`mysql-connector-j`) on the runtime classpath and a running MySQL database with a `students` table.
