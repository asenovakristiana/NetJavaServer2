package netJava2026_project_final_fn25657_version2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static final int PORT = 3500;

    public static void main(String[] args) throws IOException {
        System.out.println("Server started on port " + PORT);

        ServerSocket serverSocket = new ServerSocket(PORT);

        while (true) {
            Socket client = serverSocket.accept();
            new Thread(() -> handleClient(client)).start();
        }
    }

    private static void handleClient(Socket socket) {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String line;

            while ((line = in.readLine()) != null) {

                String[] parts = line.split(" ", 4);
                String cmd = parts[0].toUpperCase();

                String response;

                switch (cmd) {

                    case "LIST":
                        response = TaskStore.listTasks();
                        break;

                    case "TAKE":
                        response = TaskStore.takeTask(parts[1], parts[2]);
                        break;

                    case "STATUS":
                        response = TaskStore.statusTask(parts[1]);
                        break;

                    case "RESULT":
                        response = TaskStore.resultTask(parts[1], parts[2], parts[3]);
                        break;

                    case "FREE":
                        response = TaskStore.freeTask(parts[1], parts[2]);
                        break;

                    case "EXECUTE":
                        TaskStore.TaskInfo t = TaskStore.getTask(parts[1]);

                        if (t == null) {
                            response = "No such task";
                        } else if (t.status != TaskStore.Status.TAKEN) {
                            response = "Task not taken";
                        } else if (!parts[2].equals(t.owner)) {
                            response = "You are not owner of this task";
                        } else {
                            String result = TaskExecutor.execute(t);
                            t.outputFile = result;
                            t.result = result;
                            response = "Task executed: " + result;
                        }
                        break;

                    default:
                        response = "Unknown command";
                }

                out.println(response);
                out.println("END");
            }

        } catch (Exception e) {
            System.out.println("Client disconnected");
        }
    }
}
