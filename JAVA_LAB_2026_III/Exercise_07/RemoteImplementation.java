import java.rmi.*;
import java.rmi.server.*;

public class RemoteImplementation extends UnicastRemoteObject
        implements RemoteInterface {

    public RemoteImplementation() throws RemoteException {
        super();
    }

    public int add(int a, int b) throws RemoteException {
        return a + b;
    }
}