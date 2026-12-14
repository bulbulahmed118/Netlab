
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost", 5000);

            System.out.println("Connected to Server!");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.print("Enter message: ");

                String message = sc.nextLine();

                output.println(message);

                String response = input.readLine();

                System.out.println("Server Response: " + response);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            socket.close();
            sc.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }
    }
}
