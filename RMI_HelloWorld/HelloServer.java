// Server program
import java.rmi.*;

public class HelloServer {
    public static void main(String args[]) {
        try {
            // Create the remote object.
            HelloImpl obj = new HelloImpl();

            // Register the remote object with the RMI Registry.
            Naming.rebind(
                "rmi://localhost:1099/HelloWorld",
                obj
            );

            System.out.println("Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

