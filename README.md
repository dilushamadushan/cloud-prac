# ICT3263 – Distributed Systems and Cloud Computing
**Department of ICT | Faculty of Technology | University of Ruhuna**
**Level 3 – Semester 2**

---

## 📁 Project Structure

```
cloud/
├── DS_Lab01/          → TCP Client-Server Communication
├── DS_Lab02/          → UDP Client-Server Communication
├── RMI_HelloWorld/    → Java RMI Hello World Application
├── RMI_Calculator/    → Java RMI Calculator Application
├── RPC_HelloWorld/    → SOAP/RPC Hello World Web Service
├── RestService/       → Spring Boot REST Web Service
├── .gitignore         → Git ignore rules for Java projects
└── README.md          → This file
```

---

## 🧪 Lab Summaries

| Folder | Protocol / Framework | Port | Description |
|---|---|---|---|
| [`DS_Lab01`](./DS_Lab01/README.md) | TCP | 5000 / 5002 | Stream-based client-server with student lookup |
| [`DS_Lab02`](./DS_Lab02/README.md) | UDP | 5001 / 5003 | Datagram-based client-server with student lookup |
| [`RMI_HelloWorld`](./RMI_HelloWorld/README.md) | Java RMI | 1099 | Remote method invocation – Hello World |
| [`RMI_Calculator`](./RMI_Calculator/README.md) | Java RMI | 1099 | Remote method invocation – Calculator |
| [`RPC_HelloWorld`](./RPC_HelloWorld/README.md) | SOAP / JAX-WS | 8080 | SOAP web service – Hello World |
| [`RestService`](./RestService/README.md) | REST / Spring Boot | 8080 | RESTful web service with GET endpoints |

---

## ⚙️ Prerequisites

| Tool | Version | Purpose |
|---|---|---|
| JDK | 21+ | Compile and run all Java files |
| Maven | 3.8+ | Build RPC_HelloWorld and RestService |
| VS Code | Latest | Recommended IDE |

### Check your environment
```bash
java -version
javac -version
mvn -version
```

---

## 🚀 Quick Start by Lab

### DS_Lab01 — TCP
```bash
cd DS_Lab01
javac *.java
# Terminal 1:  java StudentServer
# Terminal 2:  java StudentClient
```

### DS_Lab02 — UDP
```bash
cd DS_Lab02
javac *.java
# Terminal 1:  java UdpStudentServer
# Terminal 2:  java UdpStudentClient
```

### RMI_HelloWorld
```bash
cd RMI_HelloWorld
javac *.java
# Terminal 1:  rmiregistry 1099
# Terminal 2:  java HelloServer
# Terminal 3:  java HelloClient
```

### RMI_Calculator
```bash
cd RMI_Calculator
javac *.java
# Terminal 1:  rmiregistry 1099
# Terminal 2:  java CalculatorServer
# Terminal 3:  java CalculatorClient
```

### RPC_HelloWorld — SOAP
```bash
cd RPC_HelloWorld
mvn clean compile
# Terminal 1:  mvn exec:java "-Dexec.mainClass=HelloWorldServer"
# Terminal 2:  mvn exec:java "-Dexec.mainClass=HelloWorldClient"
```

### RestService — Spring Boot REST
```bash
cd RestService
.\mvnw.cmd spring-boot:run
# Then open in browser:
#   http://localhost:8080/service
#   http://localhost:8080/service/time?name=YourName
```

---

## 🔑 Key Concepts

| Concept | Description |
|---|---|
| **TCP** | Connection-oriented, reliable, ordered delivery via streams |
| **UDP** | Connectionless, fast, no delivery guarantee, uses datagrams |
| **RMI** | Java-to-Java remote method calls over the JVM registry |
| **SOAP/RPC** | XML-based web service protocol, described by WSDL |
| **REST** | HTTP-based architecture using `@GetMapping`, `@PostMapping` etc. |

---

## 🌐 REST Endpoints — RestService

| Method | URL | Parameter | Response |
|---|---|---|---|
| GET | `http://localhost:8080/service` | None | `Welcome to RESTful Web Services!` |
| GET | `http://localhost:8080/service/time` | `?name=Mary` | `Hello Mary! Server Time is: dd-MM-yyyy HH:mm:ss` |

---

## 📌 Notes

- Always **start the server before the client** in every lab.
- For RMI labs, always **start `rmiregistry` before the server**.
- For SOAP and REST labs, **internet access** is required on the first Maven build to download dependencies.
- UDP servers handle **one request per run** — restart the server for each new test.
- The **RestService** first run may take a few minutes while Maven downloads Spring Boot dependencies (~50 MB).
