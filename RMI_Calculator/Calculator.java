// Remote interface for calculator operations
import java.rmi.*;

public interface Calculator extends Remote {
    // Remote method for addition.
    double add(double a, double b) throws RemoteException;

    // Remote method for subtraction.
    double subtract(double a, double b) throws RemoteException;

    // Remote method for multiplication.
    double multiply(double a, double b) throws RemoteException;

    // Remote method for division.
    double divide(double a, double b) throws RemoteException;
}

