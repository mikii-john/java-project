import java.io.*;
import java.net.*;

public class WordCountClient {
    public static void main(String[] args) {
        String host = "localhost"; // or server IP
        int port = 5000;

        try (Socket socket = new Socket(host, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in))
        ) {
            // Print welcome messages from server
            String serverMsg;
            while ((serverMsg = in.readLine()) != null) {
                System.out.println(serverMsg);
                if (serverMsg.contains("Send a sentence")) break;
            }

            // Read input from user and send to server
            String userInput;
            while (true) {
                System.out.print("You: ");
                userInput = console.readLine();
                out.println(userInput);

                if (userInput.equalsIgnoreCase("exit")) break;

                // Read server response
                String response = in.readLine();
                System.out.println("Server: " + response);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
