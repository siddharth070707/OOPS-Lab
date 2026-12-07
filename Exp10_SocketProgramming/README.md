# Exp 10 - Client-server connection using sockets

## Program

### Server.java

```java
// ===== Server.java =====
// Veerla Nikhil Siddharth
// 2117250020503

package task;

import java.io.*;
import java.net.*;

public class Server {
    static final int PORT = 5050;

     static void banner() {
         System.out.println("----------------------------");
         System.out.println("Veerla Nikhil Siddharth");
         System.out.println("2117250020503");
         System.out.println("----------------------------");
     }

     static void handle(Socket client) throws IOException {
         try (Socket s = client;
              BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
              PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {

                System.out.println("Server: Client Connected");

                String msg = in.readLine();
                if (msg == null)
                    msg = "";

                System.out.println("Server: Received: " + msg);
                out.println("Welcome Client");
          }
     }

     public static void main(String[] args) {
         banner();

          try (ServerSocket ss = new ServerSocket(PORT)) {
              System.out.println("Server started...");

              while (true) {
                  System.out.println("Server: Waiting...");
                  handle(ss.accept());
                  System.out.println("Server: Connection Closed");
              }
          } catch (BindException e) {
              System.out.println("Port " + PORT + " is already in use.");
          } catch (IOException e) {
              System.out.println("Server Error: " + e.getMessage());
          }
     }
}
```

### Client.java

```java
// ===== Client.java =====
// Veerla Nikhil Siddharth
// 2117250020503

package task;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    static final int PORT = 5050;
    static void banner() {

          System.out.println("----------------------------");
          System.out.println("Veerla Nikhil Siddharth");
          System.out.println("2117250020503");
          System.out.println("----------------------------");
     }

     public static void main(String[] args) {
         String host = args.length > 0 ? args[0] : "localhost";

          banner();

          try (Socket s = new Socket(host, PORT);
               PrintWriter out = new PrintWriter(s.getOutputStream(), true);
               BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
               Scanner sc = new Scanner(System.in)) {

                System.out.println("Client: Connected Successfully");

                System.out.print("Enter message: ");
                String msg = sc.nextLine();

                out.println(msg);
                System.out.println("Client: " + msg);

                String reply = in.readLine();
                if (reply != null)
                    System.out.println("Client: Reply: " + reply);

          } catch (UnknownHostException | ConnectException e) {
              System.out.println("Unable to connect to the server.");
          } catch (Exception e) {
              System.out.println("Connection Error.");
          }

          System.out.println("Client: Socket Closed");
     }
}
```

## Output

### Test Case 1: Normal message exchange

- **Input:** `args=[] | message=Hello Server`
- **Expected Output:** Server receives Hello Server; Client receives Welcome Client
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: Hello Server
Client: Reply: Welcome Client
Client: Socket Closed
```

### Test Case 2: Alphanumeric and symbols message

- **Input:** `args=[] | message=Test-123!@#`
- **Expected Output:** Server receives Test-123!@#; Client receives Welcome Client
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: Test-123!@#
Client: Reply: Welcome Client
Client: Socket Closed
```

### Test Case 3: Long sentence message

- **Input:** `args=[] | message=Object Oriented Programming Lab Socket Test`
- **Expected Output:** Server receives full sentence; Client receives Welcome Client
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: Object Oriented Programming Lab Socket Test
Client: Reply: Welcome Client
Client: Socket Closed
```

### Test Case 4: Empty message boundary

- **Input:** `args=[] | message=<empty>`
- **Expected Output:** Server receives empty string; Client receives Welcome Client
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: 
Client: Reply: Welcome Client
Client: Socket Closed
```

### Test Case 5: Explicit localhost argument

- **Input:** `args=['localhost'] | message=Ping from localhost`
- **Expected Output:** Connects to localhost:5050 and receives Welcome Client
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: Ping from localhost
Client: Reply: Welcome Client
Client: Socket Closed
```

### Test Case 6: Explicit IPv4 loopback argument (127.0.0.1)

- **Input:** `args=['127.0.0.1'] | message=Loopback check`
- **Expected Output:** Connects to 127.0.0.1:5050 and receives Welcome Client
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: Loopback check
Client: Reply: Welcome Client
Client: Socket Closed
```

### Test Case 7: Sequential multi-client request (Client B after Client A)

- **Input:** `args=[] | message=Second client message`
- **Expected Output:** Server handles multiple sequential connections
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Client: Connected Successfully
Enter message: Client: Second client message
Client: Reply: Welcome Client
Client: Socket Closed
```

### Test Case 8: Duplicate server on already-bound port 5050

- **Input:** `Start second task.Server while port 5050 is bound`
- **Expected Output:** Port 5050 is already in use.
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Port 5050 is already in use.
```

### Test Case 9: Client connection when server is offline

- **Input:** `Server stopped | message=Hello`
- **Expected Output:** Unable to connect to the server.
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Unable to connect to the server.
Client: Socket Closed
```

### Test Case 10: Client connection to invalid hostname

- **Input:** `args=["nonexistent.invalid.host"] | message=Hello`
- **Expected Output:** Unable to connect to the server.
- **Status:** PASS

**Actual Output:**
```text
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Unable to connect to the server.
Client: Socket Closed
```

### Server Execution Log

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
Server: Client Connected
Server: Received: Test-123!@#
Server: Connection Closed
Server: Waiting...
Server: Client Connected
Server: Received: Object Oriented Programming Lab Socket Test
Server: Connection Closed
Server: Waiting...
Server: Client Connected
Server: Received: 
Server: Connection Closed
Server: Waiting...
Server: Client Connected
Server: Received: Ping from localhost
Server: Connection Closed
Server: Waiting...
Server: Client Connected
Server: Received: Loopback check
Server: Connection Closed
Server: Waiting...
Server: Client Connected
Server: Received: Second client message
Server: Connection Closed
Server: Waiting...
```

## How to Run

```bash
javac -d bin src/task/Server.java src/task/Client.java
java -cp bin task.Server   # Terminal 1
java -cp bin task.Client   # Terminal 2
```
