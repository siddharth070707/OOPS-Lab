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

### Output 1

![Output 1](output/1.png)

### Output 2

![Output 2](output/2.png)

### Output 3

![Output 3](output/3.png)

### Output 4

![Output 4](output/4.png)

### Output 5

![Output 5](output/5.png)

### Output 6

![Output 6](output/6.png)

### Output 7

![Output 7](output/7.png)

### Output 8

![Output 8](output/8.png)

### Output 9

![Output 9](output/9.png)

### Output 10

![Output 10](output/10.png)
