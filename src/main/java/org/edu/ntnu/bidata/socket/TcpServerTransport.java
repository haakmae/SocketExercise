package org.edu.ntnu.bidata.socket;

import java.io.*;
import java.net.*;

public class TcpServerTransport implements TVServerTransport {
    private final int port;

    public TcpServerTransport(int port) {
        this.port = port;
    }

    @Override
    public void start(CommandProcessor processor) throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
                ) {
                    String command;
                    while ((command = in.readLine()) != null) {
                        out.println(processor.process(command.trim()));
                    }
                }
            }
        }
    }
}