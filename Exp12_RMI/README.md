# Exp 12 - Multithreaded Server using Java RMI

Demonstrates remote method invocation with `TaskService`, `TaskServiceImpl`, `Server`, and a multi-threaded `Client`.

## Files
- [`src/TaskService.java`](src/TaskService.java)
- [`src/TaskServiceImpl.java`](src/TaskServiceImpl.java)
- [`src/Server.java`](src/Server.java)
- [`src/Client.java`](src/Client.java)

## Compile & Run

```bash
javac -d out src/*.java
# Terminal 1
java -cp out Server
# Terminal 2
java -cp out Client
```

> **Note:** Run `Server` first (starts RMI registry on port 1099), then run `Client`.
