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
