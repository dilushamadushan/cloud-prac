import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class UdpStudentServer {
    public static void main(String[] args) throws Exception {
        // Store predefined student information
        Map<String, String[]> students = new HashMap<>();
        students.put("ICT001", new String[]{"Amal", "Distributed Systems"});
        students.put("ICT002", new String[]{"Nimal", "Computer Networks"});
        students.put("ICT003", new String[]{"Kamal", "Cloud Computing"});

        // Create a UDP server on port 5003
        try (DatagramSocket socket = new DatagramSocket(5003)) {
            System.out.println("UDP Student Server is waiting...");

            byte[] buffer = new byte[1024];

            // Create a packet to receive the client's request
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);

            // Receive the client's UDP packet
            socket.receive(request);

            // Convert the received bytes into a registration number
            String regNo = new String(
                request.getData(),
                request.getOffset(),
                request.getLength(),
                StandardCharsets.UTF_8
            );

            String responseText;

            // Search for the registration number
            if (students.containsKey(regNo)) {
                // Retrieve the student's information
                String[] info = students.get(regNo);
                // Prepare the student's name and course in responseText
                responseText = "Student Name: " + info[0] + "\nCourse: " + info[1];
            } else {
                responseText = "Student not found";
            }

            // Convert the response text into bytes
            byte[] responseBytes = responseText.getBytes(StandardCharsets.UTF_8);

            // Create a reply packet using the client's address and port
            DatagramPacket reply = new DatagramPacket(
                responseBytes,
                responseBytes.length,
                request.getAddress(),
                request.getPort()
            );

            // Send the reply packet to the client
            socket.send(reply);
        }
    }
}

