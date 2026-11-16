// Calculator server program
import java.rmi.*;

public class CalculatorServer {
    public static void main(String args[]) {
        try {
            // Create the calculator remote object.
            CalculatorImpl obj = new CalculatorImpl();

            // Register the calculator object with the RMI Registry.
            Naming.rebind(
                "rmi://localhost:1099/Calculator",
                obj
            );

            System.out.println("Calculator Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

