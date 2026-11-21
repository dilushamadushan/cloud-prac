# RMI_Calculator – Java RMI Calculator Application

**Protocol:** Java RMI (Remote Method Invocation)
**Language:** Java
**Lab Sheet:** Lab Sheet 06 – Challenging Task

---

## 📁 Files

```
RMI_Calculator/
├── Calculator.java          → Remote interface (add/subtract/multiply/divide)
├── CalculatorImpl.java      → Server-side implementation of all operations
├── CalculatorServer.java    → Registers the calculator with the RMI Registry
└── CalculatorClient.java    → Menu-driven client that calls remote operations
```

---

## 📄 File Explanations

### `Calculator.java` — Remote Interface
Declares **four remotely callable methods** for arithmetic operations.

- Extends `java.rmi.Remote`
- Each method accepts two `double` arguments and returns a `double`
- All methods declare `throws RemoteException`

```java
public interface Calculator extends Remote {
    double add(double a, double b)      throws RemoteException;
    double subtract(double a, double b) throws RemoteException;
    double multiply(double a, double b) throws RemoteException;
    double divide(double a, double b)   throws RemoteException;
}
```

---

### `CalculatorImpl.java` — Remote Implementation
The **server-side object** that performs the actual calculations.

- Extends `UnicastRemoteObject` — exports the object for remote access
- Implements `Calculator`
- Each method does the calculation on the **server side** and returns the result to the client
- `divide()` throws `ArithmeticException` if the divisor is zero

```java
public double divide(double a, double b) throws RemoteException {
    if (b == 0) throw new ArithmeticException("Cannot divide by zero");
    return a / b;
}
```

> The calculation runs **on the server** — the client only sends the numbers and receives the answer.

---

### `CalculatorServer.java` — Server Program
Creates the `CalculatorImpl` object and **registers it** in the RMI Registry under the name `Calculator`.

```java
CalculatorImpl obj = new CalculatorImpl();
Naming.rebind("rmi://localhost:1099/Calculator", obj);
System.out.println("Calculator Server is running...");
```

- Uses port **1099** (default RMI Registry port)
- Binding name `"Calculator"` must match the client's lookup name exactly

---

### `CalculatorClient.java` — Client Program
An **interactive menu-driven client** that:

1. Looks up `"Calculator"` from the RMI Registry at `localhost:1099`
2. Reads two numbers from the user via `Scanner`
3. Shows a menu of 4 operations
4. Calls the selected remote method on the server
5. Displays the result returned by the server
6. Handles `ArithmeticException` (division by zero) gracefully

```java
switch (choice) {
    case 1: result = calculator.add(a, b);      break;
    case 2: result = calculator.subtract(a, b); break;
    case 3: result = calculator.multiply(a, b); break;
    case 4: result = calculator.divide(a, b);   break;
}
System.out.println("Result: " + result);
```

---

## ▶️ How to Run

### Step 1 – Compile (once)
```bash
cd RMI_Calculator
javac *.java
```

### Step 2 – Terminal 1: Start RMI Registry
```bash
rmiregistry 1099
```
> Keep this terminal **open**.

### Step 3 – Terminal 2: Start the Server
```bash
java CalculatorServer
```
Expected output:
```
Calculator Server is running...
```

### Step 4 – Terminal 3: Run the Client
```bash
java CalculatorClient
```

**Sample interaction — Addition:**
```
Enter first number: 20
Enter second number: 10

Select Operation:
1. Addition
2. Subtraction
3. Multiplication
4. Division
Enter your choice: 1
Result: 30.0
```

**Sample interaction — Division by zero:**
```
Enter first number: 10
Enter second number: 0
Enter your choice: 4
Cannot divide by zero
```

**All operations test:**
| Input A | Input B | Operation | Expected Result |
|---|---|---|---|
| 20 | 10 | Addition | 30.0 |
| 20 | 10 | Subtraction | 10.0 |
| 20 | 10 | Multiplication | 200.0 |
| 20 | 10 | Division | 2.0 |
| 10 | 0 | Division | Error message |

---

## 🔑 Key Design Points

| Element | Purpose |
|---|---|
| `Calculator` interface | Contract — client and server share this |
| `CalculatorImpl` | Does all math on the server side |
| `Naming.rebind()` | Publishes the calculator at `rmi://localhost:1099/Calculator` |
| `Naming.lookup()` | Client fetches a stub to call server methods |
| `ArithmeticException` | Thrown server-side, caught client-side |

> ⚠️ **Start order matters:** `rmiregistry` → `CalculatorServer` → `CalculatorClient`
