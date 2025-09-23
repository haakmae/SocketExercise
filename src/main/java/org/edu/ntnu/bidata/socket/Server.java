package org.edu.ntnu.bidata.socket;

import java.io.*;
import java.net.*;

public class Server {
    private final SmartTV tv;

    public Server(int channelCount, int port) throws IOException {
        tv = new SmartTV(channelCount);
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                handleClient(clientSocket);
            }
        }
    }

    private void handleClient(Socket clientSocket) {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
        ) {
            String command;
            while ((command = in.readLine()) != null) {
                String response = processCommand(command.trim());
                out.println(response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String processCommand(String command) {
        switch (command.toUpperCase()) {
            case "TURN ON":
                tv.turnOn();
                return "TV turned ON";
            case "TURN OFF":
                tv.turnOff();
                return "TV turned OFF";
            case "IS ON":
                return tv.isOn() ? "ON" : "OFF";
            case "GET CHANNEL COUNT":
                return String.valueOf(tv.getChannelCount());
            case "GET CURRENT CHANNEL":
                return String.valueOf(tv.getCurrentChannel());
            default:
                if (command.startsWith("SET CHANNEL ")) {
                    try {
                        int channel = Integer.parseInt(command.substring(12));
                        if (tv.setChannel(channel)) {
                            return "Channel set to " + channel;
                        } else {
                            return "Invalid channel or TV is OFF";
                        }
                    } catch (NumberFormatException e) {
                        return "Invalid channel number";
                    }
                }
                return "Unknown command";
        }
    }
}