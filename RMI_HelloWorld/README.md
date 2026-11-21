# RMI_HelloWorld – Java Remote Method Invocation (Hello World)

**Protocol:** Java RMI (Remote Method Invocation)
**Language:** Java
**Lab Sheet:** Lab Sheet 06 – Exercises 2–7

---

## 📁 Files

```
RMI_HelloWorld/
├── HelloWorld.java       → Remote interface
├── HelloImpl.java        → Server-side implementation of the interface
├── HelloServer.java      → Registers the remote object with RMI Registry
└── HelloClient.java      → Looks up and calls the remote method
```

---

## 📄 File Explanations

### `HelloWorld.java` — Remote Interface
Defines the **contract** between client and server.

- Extends `java.rmi.Remote` — marks this as a remotely callable interface
- Declares `display()` which throws `RemoteException`
- Any class that implements this interface can be called remotely

```java
public interface HelloWorld extends Remote {
    public String display() throws RemoteException;
}
```

> Every method in a remote interface **must** declare `throws RemoteException` to handle network failures.

---

### `HelloImpl.java` — Remote Implementation
The **server-side object** that actually runs `display()`.

- Extends `UnicastRemoteObject` — exports this object so it can receive remote calls over TCP/IP
- Implements `HelloWorld` — fulfils the remote contract
- The constructor calls `super()` which registers the object with the RMI runtime
- `display()` returns the string `"Hello world from server"` to any caller

```java
public class HelloImpl extends UnicastRemoteObject implements HelloWorld {
    public String display() throws RemoteException {
        return "Hello world from server";
    }
}
```

---

### `HelloServer.java` — Server Program
**Creates** the remote object and **registers** it with the RMI Registry.

- Instantiates `HelloImpl`
- Calls `Naming.rebind("rmi://localhost:1099/HelloWorld", obj)` to publish it under the name `HelloWorld`
- The RMI Registry (port 1099) acts like a phone book — clients look up objects by name

```java
Naming.rebind("rmi://localhost:1099/HelloWorld", obj);
System.out.println("Server is running...");
```

---

### `HelloClient.java` — Client Program
**Looks up** the remote object and **invokes** the method as if it were local.

- Calls `Naming.lookup("rmi://localhost:1099/HelloWorld")` to get a stub (proxy) of the remote object
- Casts the returned object to `HelloWorld`
- Calls `remoteObj.display()` — the call travels over the network to the server
- Prints the result returned by the server

```java
HelloWorld remoteObj = (HelloWorld) Naming.lookup("rmi://localhost:1099/HelloWorld");
System.out.println(remoteObj.display());
```

---

## ▶️ How to Run

### Step 1 – Compile (once)
```bash
cd RMI_HelloWorld
javac *.java
```

### Step 2 – Terminal 1: Start RMI Registry
```bash
rmiregistry 1099
```
> Keep this terminal **open**. The registry must stay running.

### Step 3 – Terminal 2: Start the Server
```bash
java HelloServer
```
Expected output:
```
Server is running...
```

### Step 4 – Terminal 3: Run the Client
```bash
java HelloClient
```
Expected output:
```
Hello world from server
```

---

## 🔑 RMI Key Concepts

| Concept | Description |
|---|---|
| `Remote` interface | Marks an interface as remotely callable |
| `RemoteException` | Must be declared — handles network/RMI errors |
| `UnicastRemoteObject` | Exports the object so it can receive remote calls |
| `Naming.rebind()` | Registers a remote object under a name in the registry |
| `Naming.lookup()` | Retrieves a remote object stub by name |
| RMI Registry (1099) | A naming service that maps names to remote objects |
| Stub | A client-side proxy that forwards calls to the server |

---

## 🔄 RMI Communication Flow

```
Client                   RMI Registry (1099)       Server
  |                            |                      |
  |                            |   rebind("HelloWorld")|
  |                            |<---------------------|
  |   lookup("HelloWorld")     |                      |
  |------------------------->  |                      |
  |   <stub returned>          |                      |
  |<--------------------------  |                      |
  |                                                    |
  |   display()  [via stub → network → server]        |
  |-------------------------------------------------->|
  |   "Hello world from server"                       |
  |<--------------------------------------------------|
```

> ⚠️ **Start order matters:** `rmiregistry` → Server → Client
