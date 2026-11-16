// Calculator client program
import java.rmi.*;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String args[]) {
        try {
            // Look up the calculator service in the RMI Registry.
            Calculator calculator =
                (Calculator) Naming.lookup(
                    "rmi://localhost:1099/Calculator"
                );

            Scanner sc = new Scanner(System.in);

            // Read the two numbers from the user.
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            // Display the available operations.
            System.out.println("\nSelect Operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            double result;

            // Call the selected remote method on the server.
            switch (choice) {
                case 1:
                    result = calculator.add(a, b);
                    break;
                case 2:
                    result = calculator.subtract(a, b);
                    break;
                case 3:
                    result = calculator.multiply(a, b);
                    break;
                case 4:
                    result = calculator.divide(a, b);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    return;
            }

            // Display the result returned by the server.
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

