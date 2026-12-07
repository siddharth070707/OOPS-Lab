# Exp 10 - Client-Server Socket Programming

Implements TCP socket communication between Server and Client on port 5050.

## Files
- [`src/task/Server.java`](src/task/Server.java)
- [`src/task/Client.java`](src/task/Client.java)

## Compile & Run

```bash
javac -d out src/task/Server.java src/task/Client.java
# Terminal 1
java -cp out task.Server
# Terminal 2
java -cp out task.Client
```

> **Note:** Start `task.Server` in one terminal, then run `task.Client` in another.
