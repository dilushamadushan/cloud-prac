import java.net.*;
import java.nio.charset.StandardCharsets;

public class UdpServer {
    public static void main(String[] args) throws Exception {
        // Step 1: Create a UDP socket on port 5001
        try (DatagramSocket socket = new DatagramSocket(5001)) {
            System.out.println("UDP Server is waiting for a client...");

            byte[] buffer = new byte[1024];

            // Step 2: Create a packet to receive data
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);

            // Step 3: Receive the client's packet
            socket.receive(request);

            // Step 4: Convert the received bytes to text
            String message = new String(
                request.getData(),
                request.getOffset(),
                request.getLength(),
                StandardCharsets.UTF_8
            );
            System.out.println("Client says: " + message);

            // Step 5: Prepare a reply message
            byte[] response = ("Hello from UDP server! You said: " + message)
                              .getBytes(StandardCharsets.UTF_8);

            // Step 6: Create a reply packet
            DatagramPacket reply = new DatagramPacket(
                response,
                response.length,
                request.getAddress(),
                request.getPort()
            );

            // Step 7: Send the reply
            socket.send(reply);
        }
    }
}

