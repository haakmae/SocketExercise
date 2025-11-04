package org.edu.ntnu.bidata.socket;

import java.io.*;
import java.net.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Client {
    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private final BlockingQueue<String> responseQueue;
    private final Thread listenerThread;
    private volatile boolean running;

    public Client(String host, int port) throws IOException {
        this.socket = new Socket(host, port);
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.out = new PrintWriter(socket.getOutputStream(), true);
        this.responseQueue = new LinkedBlockingQueue<>();
        this.running = true;

        // Start background thread to handle incoming messages
        listenerThread = new Thread(this::listenForMessages);
        listenerThread.setDaemon(true);
        listenerThread.start();
    }

    private void listenForMessages() {
        try {
            String line;
            while (running && (line = in.readLine()) != null) {
                if (line.startsWith("RESPONSE: ")) {
                    responseQueue.put(line.substring(9));
                } else if (line.startsWith("NOTIFY: ")) {
                    System.out.println("Notification: " + line.substring(8));
                }
            }
        } catch (IOException | InterruptedException e) {
            if (running) {
                System.err.println("Error in listener thread: " + e.getMessage());
            }
        }
    }

    public String sendCommand(String command) throws IOException {
        try {
            out.println(command);
            return responseQueue.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for response");
        }
    }

    public void close() {
        running = false;
        try {
            if (socket != null && !socket.isClosed()) socket.close();
            if (in != null) in.close();
            if (out != null) out.close();
            listenerThread.interrupt();
        } catch (IOException e) {
            System.err.println("Error closing client: " + e.getMessage());
        }
    }
}
