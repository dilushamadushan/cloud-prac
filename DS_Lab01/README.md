# DS_Lab01 – TCP Client-Server Communication

**Protocol:** TCP (Transmission Control Protocol)
**Language:** Java
**Lab Sheet:** Distributed Systems – Part C & Task 01

---

## 📁 Files

```
DS_Lab01/
├── TcpServer.java        → Basic TCP echo server (port 5000)
├── TcpClient.java        → Basic TCP echo client (port 5000)
├── StudentServer.java    → Student information TCP server (port 5002)
└── StudentClient.java    → Student information TCP client (port 5002)
```

---

## 📄 File Explanations

### `TcpServer.java`
Creates a TCP server on **port 5000** that:
1. Waits for one client connection using `ServerSocket.accept()`
2. Reads a text message sent by the client via `BufferedReader`
3. Echoes the message back with a prefix using `PrintWriter`
4. Closes the socket and server

**Key classes:** `ServerSocket`, `Socket`, `BufferedReader`, `PrintWriter`

---

### `TcpClient.java`
Connects to the TCP server at **localhost:5000** and:
1. Establishes a `Socket` connection to the server
2. Reads a message from the keyboard (`System.in`)
3. Sends the message to the server via `PrintWriter`
4. Waits for and displays the server's reply using `BufferedReader`

**Key classes:** `Socket`, `BufferedReader`, `PrintWriter`

---

### `StudentServer.java`
An extended TCP server on **port 5002** that:
1. Preloads a `HashMap` of student records (reg no → name + course)
2. Accepts one client connection
3. Reads a registration number sent by the client
4. Looks up the registration number in the map
5. Sends back the student's name and course, or `"Student not found"`

**Predefined students:**
| Reg No | Name | Course |
|---|---|---|
| ICT001 | Amal | Distributed Systems |
| ICT002 | Nimal | Computer Networks |
| ICT003 | Kamal | Cloud Computing |

---

### `StudentClient.java`
Connects to the student server at **localhost:5002** and:
1. Prompts the user to enter a registration number
2. Sends it to the server via TCP
3. Reads and displays the server's response (name + course, or error)

---

## ▶️ How to Run

### Step 1 – Compile
```bash
cd DS_Lab01
javac *.java
```

### Step 2 – Basic Echo (Exercises 3 & 4)

**Terminal 1 — Start server:**
```bash
java TcpServer
```
> Output: `Server is waiting for a client...`

**Terminal 2 — Start client:**
```bash
java TcpClient
```
> Enter any message. The server echoes it back.

**Expected output:**
```
Enter a message: Hello
Server replies: Hello from server! You said: Hello
```

---

### Step 3 – Student Information Service (Task 01)

**Terminal 1 — Start server:**
```bash
java StudentServer
```
> Output: `Server is waiting for a client...`

**Terminal 2 — Start client:**
```bash
java StudentClient
```

**Sample interaction:**
```
Enter registration number: ICT001
Name: Amal
Course: Distributed Systems
```
```
Enter registration number: ICT999
Student not found
```

---

## 🔑 TCP Key Concepts

| Concept | Description |
|---|---|
| `ServerSocket(port)` | Opens a port and listens for connections |
| `accept()` | Blocks until a client connects; returns a `Socket` |
| `getInputStream()` | Gets the byte stream to read data from the client |
| `getOutputStream()` | Gets the byte stream to send data to the client |
| `readLine()` | Reads one line of text from the stream |
| `println()` | Sends one line of text to the stream |
| `close()` | Releases the socket and its resources |

> **TCP guarantees** ordered, reliable delivery — every byte sent arrives in order.
