import java.rmi.*;

public class Server {
    public static void main(String[] args) throws Exception {

        RemoteImplementation obj = new RemoteImplementation();

        Naming.rebind("rmi://localhost/AddService", obj);

        System.out.println("Server is ready...");
    }
}