package org.edu.ntnu.bidata.socket;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class TcpServerTransport implements TVServerTransport {
    private final int port;
    private final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();
    private final ExecutorService executorService = Executors.newCachedThreadPool();

    public TcpServerTransport(int port) {
        this.port = port;
    }

    @Override
    public void start(CommandProcessor processor) throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("TV Server started on port " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New remote connected: " + clientSocket.getInetAddress());
                ClientHandler clientHandler = new ClientHandler(clientSocket, processor, this);
                executorService.execute(clientHandler);
            }
        } finally {
            executorService.shutdown();
        }
    }

    public void registerClient(ClientHandler client) {
        clients.add(client);
        System.out.println("Remote registered. Total remotes connected: " + clients.size());
    }

    public void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println("Remote disconnected. Total remotes connected: " + clients.size());
    }

    public void notifyOtherClients(ClientHandler sender, String message) {
        clients.stream()
                .filter(client -> client != sender)
                .forEach(client -> client.sendMessage(message));
    }
}