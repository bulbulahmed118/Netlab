
import java.io.*;
import java.net.*;
import java.time.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);

            System.out.println("Server is waiting for client...");

            Socket socket = server.accept();

            System.out.println("Client Connected!");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            String message;

            while ((message = input.readLine()) != null) {
                System.out.println("Client: " + message);

                if (message.equalsIgnoreCase("Hi")) {
                    output.println("Hello");
                }
                else if (message.equalsIgnoreCase("Date")) {
                    output.println(LocalDate.now());
                }
                else if (message.equalsIgnoreCase("Time")) {
                    output.println(LocalTime.now());
                }
                else if (message.equalsIgnoreCase("IP")) {
                    output.println(
                        InetAddress.getLocalHost().getHostAddress()
                    );
                }
                else if (message.equalsIgnoreCase("exit")) {
                    output.println("Connection closed");
                    break;
                }
                else {
                    output.println("Invalid Request");
                }
            }

            socket.close();
            server.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
