package org.edu.ntnu.bidata.socket;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int channelCount = 10; // Example: 10 channels
        int port = 12345;      // Example port

        try {
            new Server(channelCount, port);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}