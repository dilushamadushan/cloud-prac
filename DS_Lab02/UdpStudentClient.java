import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class UdpStudentClient {
    public static void main(String[] args) throws Exception {
        // Create a UDP client socket
        try (DatagramSocket socket = new DatagramSocket()) {
            // Read input from the keyboard
            BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in));
            System.out.print("Enter registration number: ");
            String regNo = keyboard.readLine();

            // Convert the registration number into bytes
            byte[] message = regNo.getBytes(StandardCharsets.UTF_8);

            // Get the server's address
            InetAddress address = InetAddress.getByName("localhost");

            // Create a UDP request packet for port 5003
            DatagramPacket request = new DatagramPacket(
                message,
                message.length,
                address,
                5003
            );

            // Send the request packet
            socket.send(request);

            byte[] buffer = new byte[1024];

            // Create a packet to receive the server's response
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);

            // Receive the server's reply
            socket.receive(response);

            // Convert the received bytes into text
            String reply = new String(
                response.getData(),
                response.getOffset(),
                response.getLength(),
                StandardCharsets.UTF_8
            );

            // Display the server's response
            System.out.println(reply);
        }
    }
}

