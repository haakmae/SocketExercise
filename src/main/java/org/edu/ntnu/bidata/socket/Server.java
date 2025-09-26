package org.edu.ntnu.bidata.socket;

import java.util.*;

public class Server implements CommandProcessor {
    private final SmartTV tv;
    private final Map<String, CommandHandler> handlers = new HashMap<>();

    public Server(int channelCount, TVServerTransport transport) throws Exception {
        tv = new SmartTV(channelCount);
        registerHandlers();
        transport.start(this);
    }

    private void registerHandlers() {
        handlers.put("TURN ON", cmd -> { tv.turnOn(); return "TV turned ON"; });
        handlers.put("TURN OFF", cmd -> { tv.turnOff(); return "TV turned OFF"; });
        handlers.put("IS ON", cmd -> tv.isOn() ? "ON" : "OFF");
        handlers.put("GET CHANNEL COUNT", cmd -> {
            if (!tv.isOn()) return "Invalid channel or TV is OFF";
            return String.valueOf(tv.getChannelCount());
        });
        handlers.put("GET CURRENT CHANNEL", cmd -> {
            if (!tv.isOn()) return "Invalid channel or TV is OFF";
            return String.valueOf(tv.getCurrentChannel());
        });
        handlers.put("SET CHANNEL", cmd -> {
            if (!tv.isOn()) return "Invalid channel or TV is OFF";
            try {
                int channel = Integer.parseInt(cmd.split(" ")[2]);
                return tv.setChannel(channel) ? "Channel set to " + channel : "Invalid channel or TV is OFF";
            } catch (Exception e) {
                return "Invalid channel number";
            }
        });
        handlers.put("CHANNEL UP", cmd -> {
            if (!tv.isOn()) return "Invalid channel or TV is OFF";
            int current = tv.getCurrentChannel();
            int max = tv.getChannelCount();
            int next = current == max ? 1 : current + 1;
            tv.setChannel(next);
            return "Channel set to " + next;
        });

        handlers.put("CHANNEL DOWN", cmd -> {
            if (!tv.isOn()) return "Invalid channel or TV is OFF";
            int current = tv.getCurrentChannel();
            int max = tv.getChannelCount();
            int next = current == 1 ? max : current - 1;
            tv.setChannel(next);
            return "Channel set to " + next;
        });
    }

    @Override
    public String process(String command) {
        String key = command.startsWith("SET CHANNEL") ? "SET CHANNEL" : command.toUpperCase();
        CommandHandler handler = handlers.get(key);
        return handler != null ? handler.handle(command) : "Unknown command";
    }
}