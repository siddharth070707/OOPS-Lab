# Experiment 10: Client-Server Socket Programming

## Aim
Write a Java client-server application communicating over TCP sockets.

## Program Description
`Server.java` listens on TCP port `5050`, accepts client connections, logs incoming messages, and replies with `Welcome Client`. `Client.java` connects to `localhost:5050` (or a host argument), sends a user message, and prints the server reply.

## Source Code
- [`src/task/Server.java`](src/task/Server.java)
- [`src/task/Client.java`](src/task/Client.java)

## Required Dependencies
- Standard JDK (`java.net.*`, `java.io.*`)

## Compilation and Execution
```bash
javac -d bin src/task/Server.java src/task/Client.java
# Terminal 1
java -cp bin task.Server
# Terminal 2
java -cp bin task.Client
```

## Output
### Server ([`output/server_output.txt`](output/server_output.txt))
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Server started...
Server: Waiting...
Server: Client Connected
Server: Received: Hello Server
Server: Connection Closed
Server: Waiting...
```

### Client ([`output/client_output.txt`](output/client_output.txt))
```text
Input:
Hello Server

Output:
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: Hello Server
Client: Reply: Welcome Client
Client: Socket Closed
```
