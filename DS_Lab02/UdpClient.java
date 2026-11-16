import java.net.*;
import java.nio.charset.StandardCharsets;

public class UdpClient {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket()) {
            // Step 1: Convert the message to bytes
            byte[] message = "Hello from UDP client!".getBytes(StandardCharsets.UTF_8);

            InetAddress address = InetAddress.getByName("localhost");

            // Step 2: Create the request packet
            DatagramPacket request = new DatagramPacket(
                message,
                message.length,
                address,
                5001
            );

            // Step 3: Send the request
            socket.send(request);

            byte[] buffer = new byte[1024];

            // Step 4: Create a packet to receive the reply
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);

            // Step 5: Receive the reply
            socket.receive(response);

            String reply = new String(
                response.getData(),
                response.getOffset(),
                response.getLength(),
                StandardCharsets.UTF_8
            );
            System.out.println("Server replies: " + reply);
        }
    }
}

