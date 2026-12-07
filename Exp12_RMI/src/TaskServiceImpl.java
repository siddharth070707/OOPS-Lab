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
