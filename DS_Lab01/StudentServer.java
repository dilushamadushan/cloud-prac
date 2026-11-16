import java.io.*;
import java.net.*;
import java.util.HashMap;
import java.util.Map;

public class StudentServer {
    public static void main(String[] args) throws IOException {
        // Store predefined student information
        Map<String, String[]> students = new HashMap<>();
        students.put("ICT001", new String[]{"Amal", "Distributed Systems"});
        students.put("ICT002", new String[]{"Nimal", "Computer Networks"});
        students.put("ICT003", new String[]{"Kamal", "Cloud Computing"});

        // Create a TCP server on port 5002
        ServerSocket server = new ServerSocket(5002);
        System.out.println("Server is waiting for a client...");

        // Wait for a client connection
        Socket socket = server.accept();

        // Create input and output streams
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true);

        // Receive the registration number from the client
        String regNo = in.readLine();

        // Check whether the registration number exists and respond
        if (students.containsKey(regNo)) {
            // Retrieve the student's information
            String[] info = students.get(regNo);
            // Send the student's name and course
            out.println("Name: " + info[0]);
            out.println("Course: " + info[1]);
        } else {
            // Send error message
            out.println("Student not found");
        }

        // Close the connection and server
        socket.close();
        server.close();
    }
}

