package org.edu.ntnu.bidata.socket;

import java.io.*;
import java.net.*;

public class Client {
  private final String host;
  private final int port;
  private Socket socket;
  private BufferedReader in;
  private PrintWriter out;

  public Client(String host, int port) throws IOException {
    this.host = host;
    this.port = port;
    connect();
  }

  private void connect() throws IOException {
    socket = new Socket(host, port);
  }
}
