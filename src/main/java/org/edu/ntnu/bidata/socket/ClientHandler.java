package org.edu.ntnu.bidata.socket;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final CommandProcessor processor;
    private final TcpServerTransport server;
    private PrintWriter out;

    public ClientHandler(Socket socket, CommandProcessor processor, TcpServerTransport server) {
        this.clientSocket = socket;
        this.processor = processor;
        this.server = server;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true)
        ) {
            this.out = writer;
            server.registerClient(this);

            String command;
            while ((command = in.readLine()) != null) {
                String response = processor.process(command.trim());
                // Add RESPONSE: prefix
                writer.println("RESPONSE: " + response);

                // If the command changes the channel, notify other clients with NOTIFY: prefix
                if (command.startsWith("SET CHANNEL") ||
                        command.startsWith("CHANNEL UP") ||
                        command.startsWith("CHANNEL DOWN")) {
                    String current = processor.process("GET CURRENT CHANNEL");
                    server.notifyOtherClients(this, "NOTIFY: Channel changed to " + current);
                }
            }
        } catch (IOException e) {
            System.err.println("Error handling client: " + e.getMessage());
        } finally {
            server.removeClient(this);
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.err.println("Error closing client socket: " + e.getMessage());
            }
        }
    }



    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        }
    }
}
