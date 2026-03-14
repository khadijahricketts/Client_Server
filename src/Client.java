import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    static final String SERVER_IP = "127.0.0.1";
    static final int PORT = 8080;

    public static void main(String[] args) {

        try (
                Socket socket = new Socket(SERVER_IP, PORT);
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {

            System.out.println("Connected to server.");

            while (true) {

                System.out.print("Client: ");
                String message = scanner.nextLine();

                output.println(message);

                String response = input.readLine();

                if (response == null) {
                    System.out.println("Server disconnected.");
                    break;
                }

                System.out.println(response);
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
