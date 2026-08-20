import java.rmi.*;

public class Client {
    public static void main(String[] args) throws Exception {

        RemoteInterface obj =
            (RemoteInterface) Naming.lookup(
                "rmi://localhost/AddService");

        int result = obj.add(10, 20);

        System.out.println("Result = " + result);
    }
}