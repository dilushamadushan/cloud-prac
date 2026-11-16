import java.io.*;
import java.net.*;

public class TcpServer {
    public static void main(String[] args) throws IOException {
        // Step 1: Create a server on port 5000
        ServerSocket server = new ServerSocket(5000);

        System.out.println("Server is waiting for a client...");

        // Step 2: Wait for a client
        Socket socket = server.accept();

        // Step 3: Create an input stream
        BufferedReader in = new BufferedReader(
            new InputStreamReader(
                socket.getInputStream()
            )
        );

        // Step 4: Create an output stream
        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true
        );

        // Step 5: Receive a message
        String message = in.readLine();
        System.out.println("Client says: " + message);

        // Step 6: Send a reply
        out.println("Hello from server! You said: " + message);

        socket.close();
        server.close();
    }
}

