# Experiment 12: Multithreaded Server using Java RMI

## Aim
Write a Java RMI application with a remote service interface, implementation, server registry, and concurrent multithreaded clients.

## Program Description
`TaskService.java` defines the `Remote` interface; `TaskServiceImpl.java` extends `UnicastRemoteObject` to execute timed tasks concurrently; `Server.java` starts the RMI registry on port `1099`; `Client.java` spawns one thread per client request.

## Source Code
- [`src/TaskService.java`](src/TaskService.java)
- [`src/TaskServiceImpl.java`](src/TaskServiceImpl.java)
- [`src/Server.java`](src/Server.java)
- [`src/Client.java`](src/Client.java)

## Required Dependencies
- Standard JDK (`java.rmi.*`)

## Compilation and Execution
```bash
javac -d bin src/*.java
# Terminal 1
java -cp bin Server
# Terminal 2
java -cp bin Client
```

## Output
### Server ([`output/server_output.txt`](output/server_output.txt))
```text
Server Ready
Server: RMI TCP Connection(6)-127.0.0.1 Processing Request 1 from C1
Server: RMI TCP Connection(5)-127.0.0.1 Processing Request 2 from C2
Server: RMI TCP Connection(5)-127.0.0.1 Completed Request 2 from C2
Server: RMI TCP Connection(6)-127.0.0.1 Completed Request 1 from C1
```

### Client ([`output/client_output.txt`](output/client_output.txt))
```text
Input:
2
C1 300
C2 150

Output:
Enter number of clients: Enter Client ID and duration (ms) for client 1: Enter Client ID and duration (ms) for client 2: C1: Request Sent
C2: Request Sent
C2 task completed in 150 ms (took 168 ms)
C1 task completed in 300 ms (took 322 ms)

Total time = 462 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```
