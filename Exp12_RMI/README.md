# Exp 12 - Multithreaded server using Java RMI

## Program

### TaskService.java

```java
// ===== TaskService.java =====
// Veerla Nikhil Siddharth
// 2117250020503

import java.rmi.*;

public interface TaskService extends Remote {
    String executeTask(String clientId, int duration) throws RemoteException;
}
```

### TaskServiceImpl.java

```java
// ===== TaskServiceImpl.java =====
// Veerla Nikhil Siddharth
// 2117250020503

import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

class TaskServiceImpl extends UnicastRemoteObject implements TaskService {
    static int count = 0;

     TaskServiceImpl() throws RemoteException { super(); }

     public String executeTask(String clientId, int duration) throws RemoteException {
         int id;
         synchronized (TaskServiceImpl.class) { id = ++count; }
         String t = Thread.currentThread().getName();
         System.out.println("Server: " + t + " Processing Request " + id + " from " + clientId);
         try { Thread.sleep(duration); } catch (Exception e) {}
         System.out.println("Server: " + t + " Completed Request " + id + " from " + clientId);
         return clientId + " task completed in " + duration + " ms";
     }
}
```

### Server.java

```java
// ===== Server.java =====
// Veerla Nikhil Siddharth
// 2117250020503

import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

public class Server {
    public static void main(String[] a) throws Exception {
        LocateRegistry.createRegistry(1099);
        Naming.rebind("rmi://localhost:1099/TaskServer", new TaskServiceImpl());
        System.out.println("Server Ready");
    }
}
```

### Client.java

```java
// ===== Client.java =====
// Veerla Nikhil Siddharth
// 2117250020503

import java.rmi.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of clients: ");
        int n = sc.nextInt();
        String[] ids = new String[n];
        int[] dur = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Client ID and duration (ms) for client " + (i + 1) + ": ");
            ids[i] = sc.next();

              dur[i] = sc.nextInt();
          }
          long start = System.currentTimeMillis();
          Thread[] th = new Thread[n];
          for (int i = 0; i < n; i++) {
              final String id = ids[i];
              final int d = dur[i];
              th[i] = new Thread(() -> {
                  try {
                      TaskService s = (TaskService) Naming.lookup("rmi://localhost:1099/TaskServer");
                      long t1 = System.currentTimeMillis();
                      System.out.println(id + ": Request Sent");
                      String r = s.executeTask(id, d);
                      System.out.println(r + " (took " + (System.currentTimeMillis() - t1) + " ms)");
                  } catch (Exception e) {
                      System.out.println("Client Error: " + e.getMessage());
                  }
              });
              th[i].start();
          }
          for (Thread t : th) {
              try { t.join(); } catch (Exception e) {}
          }
          System.out.println("\nTotal time = " + (System.currentTimeMillis() - start) + " ms");

          System.out.println("============================");
          System.out.println("Name: Veerla Nikhil Siddharth");
          System.out.println("Register number: 2117250020503");
          System.out.println("============================");
          sc.close();
     }
}
```

## Output

### Output 1 (Server)

```text
Server Ready
Server: RMI TCP Connection(6)-127.0.0.1 Processing Request 1 from C2
Server: RMI TCP Connection(5)-127.0.0.1 Processing Request 2 from C1
Server: RMI TCP Connection(6)-127.0.0.1 Completed Request 1 from C2
Server: RMI TCP Connection(5)-127.0.0.1 Completed Request 2 from C1
```

### Output 2 (Client - Concurrent RMI Clients)

```text
Input:
2
C1 300
C2 150

Output:
Enter number of clients: Enter Client ID and duration (ms) for client 1: Enter Client ID and duration (ms) for client 2: C2: Request Sent
C1: Request Sent
C2 task completed in 150 ms (took 174 ms)
C1 task completed in 300 ms (took 314 ms)

Total time = 454 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Output 3 (Client - Server Offline Error Case)

```text
Input:
1
C1 100

Output:
Enter number of clients: Enter Client ID and duration (ms) for client 1: Client Error: Connection refused to host: localhost; nested exception is: 
	java.net.ConnectException: Connection refused

Total time = 65 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

## How to Run

```bash
javac -d bin src/*.java
java -cp bin Server        # Terminal 1
java -cp bin Client        # Terminal 2
```
