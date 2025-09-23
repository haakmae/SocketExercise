package org.edu.ntnu.bidata.socket;

@FunctionalInterface
public interface CommandHandler {
    String handle(String command);
}