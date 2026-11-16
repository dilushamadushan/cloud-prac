import java.io.*;
import java.net.*;

public class StudentClient {
    public static void main(String[] args) throws IOException {
        // Connect to the server on port 5002
        Socket socket = new Socket("localhost", 5002);

        // Create input and output streams
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true);

        // Read input from the keyboard
        BufferedReader keyboard = new BufferedReader(
            new InputStreamReader(System.in));

        System.out.print("Enter registration number: ");
        String regNo = keyboard.readLine();

        // Send the registration number to the server
        out.println(regNo);

        // Receive and display the server's response
        String response = in.readLine();
        System.out.println(response);

        // If the student exists, read and display the course (second line)
        if (response != null && !response.equals("Student not found")) {
            String course = in.readLine();
            System.out.println(course);
        }

        socket.close();
    }
}

