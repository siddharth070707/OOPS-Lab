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

### Output 1 (Server)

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

### Output 2 (Client - Normal Client Connection)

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

### Output 3 (Client - Server Offline Edge Case)

```text
Output:
----------------------------
Veerla Nikhil Siddharth
2117250020503
----------------------------
Unable to connect to the server.
Client: Socket Closed
```

## How to Run

```bash
javac -d bin src/task/Server.java src/task/Client.java
java -cp bin task.Server   # Terminal 1
java -cp bin task.Client   # Terminal 2
```
