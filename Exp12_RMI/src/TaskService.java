// ===== TaskService.java =====
// Veerla Nikhil Siddharth
// 2117250020503

import java.rmi.*;

public interface TaskService extends Remote {
    String executeTask(String clientId, int duration) throws RemoteException;
}
