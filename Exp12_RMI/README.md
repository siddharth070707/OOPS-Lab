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

### Test Case 1: Single RMI client request

- **Input:** `1 | C1 100`
- **Expected Output:** C1 task completed in 100 ms
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: C1: Request Sent
C1 task completed in 100 ms (took 122 ms)

Total time = 301 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 2: Two concurrent clients (C1 slower than C2)

- **Input:** `2 | C1 300 | C2 100`
- **Expected Output:** C2 completes before C1 concurrently
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: Enter Client ID and duration (ms) for client 2: C2: Request Sent
C1: Request Sent
C2 task completed in 100 ms (took 109 ms)
C1 task completed in 300 ms (took 303 ms)

Total time = 470 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 3: Three concurrent clients

- **Input:** `3 | C1 250 | C2 80 | C3 150`
- **Expected Output:** All 3 tasks complete concurrently
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: Enter Client ID and duration (ms) for client 2: Enter Client ID and duration (ms) for client 3: C1: Request Sent
C2: Request Sent
C3: Request Sent
C2 task completed in 80 ms (took 89 ms)
C3 task completed in 150 ms (took 152 ms)
C1 task completed in 250 ms (took 259 ms)

Total time = 432 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 4: Four clients with equal duration

- **Input:** `4 | A 120 | B 120 | C 120 | D 120`
- **Expected Output:** All 4 tasks complete concurrently
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: Enter Client ID and duration (ms) for client 2: Enter Client ID and duration (ms) for client 3: Enter Client ID and duration (ms) for client 4: A: Request Sent
B: Request Sent
C: Request Sent
D: Request Sent
B task completed in 120 ms (took 131 ms)
D task completed in 120 ms (took 122 ms)
A task completed in 120 ms (took 131 ms)
C task completed in 120 ms (took 131 ms)

Total time = 352 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 5: Five-client concurrent load test

- **Input:** `5 | T1 50 | T2 100 | T3 150 | T4 200 | T5 250`
- **Expected Output:** All 5 tasks complete concurrently
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: Enter Client ID and duration (ms) for client 2: Enter Client ID and duration (ms) for client 3: Enter Client ID and duration (ms) for client 4: Enter Client ID and duration (ms) for client 5: T1: Request Sent
T5: Request Sent
T3: Request Sent
T4: Request Sent
T2: Request Sent
T1 task completed in 50 ms (took 61 ms)
T2 task completed in 100 ms (took 102 ms)
T3 task completed in 150 ms (took 161 ms)
T4 task completed in 200 ms (took 209 ms)
T5 task completed in 250 ms (took 259 ms)

Total time = 472 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 6: Zero-duration task boundary

- **Input:** `1 | Fast 0`
- **Expected Output:** Fast task completed in 0 ms
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: Fast: Request Sent
Fast task completed in 0 ms (took 7 ms)

Total time = 253 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 7: Zero clients boundary (n=0)

- **Input:** `0`
- **Expected Output:** Total time printed without remote calls
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: 
Total time = 0 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 8: Sequential server request ID continuation

- **Input:** `1 | Next 50`
- **Expected Output:** Next task completed in 50 ms
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: Next: Request Sent
Next task completed in 50 ms (took 57 ms)

Total time = 283 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 9: Duplicate RMI Server on already-bound port 1099

- **Input:** `Start second Server while port 1099 is active`
- **Expected Output:** Throws ExportException: Port already in use: 1099
- **Status:** PASS

**Actual Output:**
```text
Exception in thread "main" java.rmi.server.ExportException: Port already in use: 1099; nested exception is:
```

### Test Case 10: Client lookup when RMI Server is offline

- **Input:** `Server stopped | 1 | C1 100`
- **Expected Output:** Client Error: Connection refused to host
- **Status:** PASS

**Actual Output:**
```text
Enter number of clients: Enter Client ID and duration (ms) for client 1: Client Error: Connection refused to host: localhost; nested exception is: 
	java.net.ConnectException: Connection refused

Total time = 79 ms
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Server Execution Log

```text
Server Ready
Server: RMI TCP Connection(4)-172.17.0.2 Processing Request 1 from C1
Server: RMI TCP Connection(4)-172.17.0.2 Completed Request 1 from C1
Server: RMI TCP Connection(8)-172.17.0.2 Processing Request 2 from C2
Server: RMI TCP Connection(7)-172.17.0.2 Processing Request 3 from C1
Server: RMI TCP Connection(8)-172.17.0.2 Completed Request 2 from C2
Server: RMI TCP Connection(7)-172.17.0.2 Completed Request 3 from C1
Server: RMI TCP Connection(12)-172.17.0.2 Processing Request 4 from C3
Server: RMI TCP Connection(13)-172.17.0.2 Processing Request 5 from C2
Server: RMI TCP Connection(14)-172.17.0.2 Processing Request 6 from C1
Server: RMI TCP Connection(13)-172.17.0.2 Completed Request 5 from C2
Server: RMI TCP Connection(12)-172.17.0.2 Completed Request 4 from C3
Server: RMI TCP Connection(14)-172.17.0.2 Completed Request 6 from C1
Server: RMI TCP Connection(20)-172.17.0.2 Processing Request 7 from B
Server: RMI TCP Connection(21)-172.17.0.2 Processing Request 8 from A
Server: RMI TCP Connection(22)-172.17.0.2 Processing Request 9 from C
Server: RMI TCP Connection(19)-172.17.0.2 Processing Request 10 from D
Server: RMI TCP Connection(20)-172.17.0.2 Completed Request 7 from B
Server: RMI TCP Connection(21)-172.17.0.2 Completed Request 8 from A
Server: RMI TCP Connection(22)-172.17.0.2 Completed Request 9 from C
Server: RMI TCP Connection(19)-172.17.0.2 Completed Request 10 from D
Server: RMI TCP Connection(29)-172.17.0.2 Processing Request 11 from T4
Server: RMI TCP Connection(30)-172.17.0.2 Processing Request 12 from T5
Server: RMI TCP Connection(28)-172.17.0.2 Processing Request 13 from T2
Server: RMI TCP Connection(31)-172.17.0.2 Processing Request 14 from T3
Server: RMI TCP Connection(32)-172.17.0.2 Processing Request 15 from T1
Server: RMI TCP Connection(32)-172.17.0.2 Completed Request 15 from T1
Server: RMI TCP Connection(28)-172.17.0.2 Completed Request 13 from T2
Server: RMI TCP Connection(31)-172.17.0.2 Completed Request 14 from T3
Server: RMI TCP Connection(29)-172.17.0.2 Completed Request 11 from T4
Server: RMI TCP Connection(30)-172.17.0.2 Completed Request 12 from T5
Server: RMI TCP Connection(34)-172.17.0.2 Processing Request 16 from Fast
Server: RMI TCP Connection(34)-172.17.0.2 Completed Request 16 from Fast
Server: RMI TCP Connection(36)-172.17.0.2 Processing Request 17 from Next
Server: RMI TCP Connection(36)-172.17.0.2 Completed Request 17 from Next
```

## How to Run

```bash
javac -d bin src/*.java
java -cp bin Server        # Terminal 1
java -cp bin Client        # Terminal 2
```
