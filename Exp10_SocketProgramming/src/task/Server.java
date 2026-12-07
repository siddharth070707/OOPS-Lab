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
