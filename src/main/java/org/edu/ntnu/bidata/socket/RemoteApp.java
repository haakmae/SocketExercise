package org.edu.ntnu.bidata.socket;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RemoteApp {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: RemoteApp <hostname> <port>");
            return;
        }
        String host = args[0];
        int port = Integer.parseInt(args[1]);

        try (BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {
            Client client = new Client(host, port);
            System.out.println("Connected to TV at " + host + ":" + port);
            String line;
            while ((line = console.readLine()) != null) {
                String response = client.sendCommand(line);
                System.out.println("TV: " + response);
            }
            client.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}