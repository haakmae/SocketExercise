package org.edu.ntnu.bidata.socket;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        int channelCount = 10;
        int port = 12345;

        // Start server in a separate thread
        Thread serverThread = new Thread(() -> {
            try {
                TVServerTransport transport = new TcpServerTransport(port);
                new Server(channelCount, transport);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        serverThread.start();

        // Give the server a moment to start
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}

        try (BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {
            Client client = new Client("localhost", port);
            System.out.println("Connected to TV server. Type commands:");
            String line;
            while ((line = console.readLine()) != null) {
                String response = client.sendCommand(line);
                System.out.println("Server: " + response);
            }
            client.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}