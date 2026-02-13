package netJava2026_project_final_fn25657_version2;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Commands:");
            System.out.println("  LIST");
            System.out.println("  TAKE <taskId> <clientId>");
            System.out.println("  STATUS <taskId>");
            System.out.println("  RESULT <taskId> <clientId> <result>");
            System.out.println("  EXECUTE <taskId> <clientId>");
            System.out.println("  FREE <taskId> <clientId>");
            System.out.println("  Q (exit)");
            System.out.print("Enter command: ");

            String cmd = scanner.nextLine().trim();
            if (cmd.equalsIgnoreCase("Q")) break;

            Socket socket = new Socket("127.0.0.1", 3500);

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println(cmd);

            String line;
            while ((line = in.readLine()) != null && !line.equals("END")) {
                System.out.println(line);
            }


            socket.close();
        }

        scanner.close();
    }
}
