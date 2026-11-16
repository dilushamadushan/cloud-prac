import java.io.*;
import java.net.*;

public class TcpClient {
    public static void main(String[] args) throws IOException {
        // Step 1: Connect to the server
        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(
                socket.getInputStream()
            )
        );

        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true
        );

        // Read a message from the keyboard
        BufferedReader keyboard = new BufferedReader(
            new InputStreamReader(System.in));

        // Step 2: Send a message to the server
        System.out.print("Enter a message: ");
        String message = keyboard.readLine();
        out.println(message);

        // Step 3: Receive the server's reply
        String reply = in.readLine();
        System.out.println("Server replies: " + reply);

        socket.close();
    }
}

