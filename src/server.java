import java.io.*;
import java.net.*;
import java.util.Vector;

public class server implements Runnable {

    private static final int PORT = 6001;
    private static Vector<ClientHandler> clients = new Vector<>();

    private Socket socket;

    public server(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        ClientHandler client = null;

        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter writer = new PrintWriter(
                    socket.getOutputStream(), true);

            String username = reader.readLine();

            if (username == null || username.trim().isEmpty()) {
                username = "Guest";
            }

            client = new ClientHandler(socket, reader, writer, username.trim());

            synchronized (clients) {
                clients.add(client);
            }

            broadcast(username + " joined the chat.", client);

            String message;

            while ((message = reader.readLine()) != null) {
                if (!message.trim().isEmpty()) {
                    broadcast(client.username + ": " + message, null);
                }
            }

        } catch (IOException e) {
            System.out.println("Client disconnected.");

        } finally {
            if (client != null) {
                synchronized (clients) {
                    clients.remove(client);
                }

                broadcast(client.username + " left the chat.", client);
            }

            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Error closing connection.");
            }
        }
    }

    private static void broadcast(String message, ClientHandler sender) {

        synchronized (clients) {
            for (ClientHandler client : clients) {
                if (client != sender) {
                    client.writer.println(message);
                }
            }
        }

        System.out.println(message);
    }

    public static void main(String[] args) {

        System.out.println("Starting chat server...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server started. Waiting for clients...");

            while (true) {
                Socket clientSocket = serverSocket.accept();

                System.out.println("Client connected.");

                server newClient = new server(clientSocket);
                Thread thread = new Thread(newClient);
                thread.start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static class ClientHandler {

        Socket socket;
        BufferedReader reader;
        PrintWriter writer;
        String username;

        ClientHandler(Socket socket, BufferedReader reader,
                      PrintWriter writer, String username) {

            this.socket = socket;
            this.reader = reader;
            this.writer = writer;
            this.username = username;
        }
    }
}
