package org.edu.ntnu.bidata.socket;

import java.io.*;
import java.net.*;

public class Client {
    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;

    public Client(String host, int port) throws IOException {
        this.socket = new Socket(host, port);
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.out = new PrintWriter(socket.getOutputStream(), true);
    }

    public String sendCommand(String command) throws IOException {
        out.println(command);
        return in.readLine();
    }

  public void close() {
      try {
          if (in != null) in.close();
          if (out != null) out.close();
          if (socket != null && !socket.isClosed()) socket.close();
      } catch (IOException e) {
          // Handle exception or log as needed
      }
  }
}