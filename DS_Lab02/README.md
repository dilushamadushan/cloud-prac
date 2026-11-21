# DS_Lab02 – UDP Client-Server Communication

**Protocol:** UDP (User Datagram Protocol)
**Language:** Java
**Lab Sheet:** Distributed Systems – Part C & Task 01

---

## 📁 Files

```
DS_Lab02/
├── UdpServer.java           → Basic UDP echo server (port 5001)
├── UdpClient.java           → Basic UDP echo client (port 5001)
├── UdpStudentServer.java    → Student information UDP server (port 5003)
└── UdpStudentClient.java    → Student information UDP client (port 5003)
```

---

## 📄 File Explanations

### `UdpServer.java`
Creates a UDP server on **port 5001** that:
1. Opens a `DatagramSocket` on port 5001
2. Creates a byte buffer and a `DatagramPacket` to receive incoming data
3. Calls `socket.receive(packet)` — blocks until a datagram arrives
4. Converts the received bytes to a `String` using `StandardCharsets.UTF_8`
5. Prepares a reply, wraps it in a new `DatagramPacket` addressed to the sender
6. Sends the reply with `socket.send(reply)`

**Key classes:** `DatagramSocket`, `DatagramPacket`, `InetAddress`

---

### `UdpClient.java`
Sends a UDP datagram to the server at **localhost:5001** and:
1. Opens an unbound `DatagramSocket`
2. Converts the message string to bytes
3. Creates a `DatagramPacket` targeting `localhost:5001`
4. Sends the packet with `socket.send(request)`
5. Creates a receive buffer and waits for the server's reply
6. Decodes the reply bytes and prints the message

---

### `UdpStudentServer.java`
An extended UDP server on **port 5003** that:
1. Preloads a `HashMap` of student records
2. Receives one UDP datagram containing a registration number
3. Looks up the registration number
4. Encodes the response (name + course, or `"Student not found"`) as bytes
5. Sends a single reply datagram back to the client's address and port

**Predefined students:**
| Reg No | Name | Course |
|---|---|---|
| ICT001 | Amal | Distributed Systems |
| ICT002 | Nimal | Computer Networks |
| ICT003 | Kamal | Cloud Computing |

---

### `UdpStudentClient.java`
Connects to the student UDP server at **localhost:5003** and:
1. Reads a registration number from the keyboard
2. Encodes it to bytes and sends it as a datagram
3. Waits for the server's response datagram
4. Decodes and displays the response text

> **Note:** Unlike TCP, the response is a **single datagram** — both name and course are packed into one message separated by `\n`.

---

## ▶️ How to Run

### Step 1 – Compile
```bash
cd DS_Lab02
javac *.java
```

### Step 2 – Basic Echo (Exercises 3 & 4)

**Terminal 1 — Start server:**
```bash
java UdpServer
```
> Output: `UDP Server is waiting for a client...`

**Terminal 2 — Start client:**
```bash
java UdpClient
```

**Expected output:**
```
Server replies: Hello from UDP server! You said: Hello from UDP client!
```

---

### Step 3 – Student Information Service (Task 01)

**Terminal 1 — Start server:**
```bash
java UdpStudentServer
```
> Output: `UDP Student Server is waiting...`

**Terminal 2 — Start client:**
```bash
java UdpStudentClient
```

**Sample interaction:**
```
Enter registration number: ICT002
Student Name: Nimal
Course: Computer Networks
```
```
Enter registration number: ICT999
Student not found
```

> ⚠️ **Restart the server** before each new test — it handles one request per run.

---

## 🔑 UDP vs TCP Comparison

| Feature | TCP (`DS_Lab01`) | UDP (`DS_Lab02`) |
|---|---|---|
| Connection | Required (`accept()`) | Not required |
| Socket type | `Socket` / `ServerSocket` | `DatagramSocket` |
| Data unit | Stream | Packet (`DatagramPacket`) |
| Delivery | Guaranteed, ordered | Not guaranteed |
| Speed | Slower (handshake) | Faster (no handshake) |
| Port (exercises) | 5000 | 5001 |
| Port (Task 01) | 5002 | 5003 |

> **UDP does not guarantee delivery.** It is faster but messages may be lost or arrive out of order.
