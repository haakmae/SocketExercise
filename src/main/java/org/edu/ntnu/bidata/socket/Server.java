package org.edu.ntnu.bidata.socket;

import java.util.*;

public class Server implements CommandProcessor {
    private final SmartTVLogic tvLogic;
    private final Map<String, CommandHandler> handlers = new HashMap<>();

    public Server(int channelCount, TVServerTransport transport) throws Exception {
        tvLogic = new SmartTVLogic(channelCount);
        registerHandlers();
        transport.start(this);
    }

    private void registerHandlers() {
        handlers.put("TURN ON", cmd -> { tvLogic.turnOn(); return "TV turned ON"; });
        handlers.put("TURN OFF", cmd -> { tvLogic.turnOff(); return "TV turned OFF"; });
        handlers.put("IS ON", cmd -> tvLogic.isOn() ? "ON" : "OFF");
        handlers.put("GET CHANNEL COUNT", cmd -> {
            if (!tvLogic.isOn()) return "Invalid channel or TV is OFF";
            return String.valueOf(tvLogic.getNumberOfChannels());
        });
//        handlers.put("GET CURRENT CHANNEL", cmd -> {
//            if (!tvLogic.isOn()) return "Invalid channel or TV is OFF";
//            return String.valueOf(tvLogic.getChannel());
//        });
        handlers.put("GET CURRENT CHANNEL", cmd -> {
            if (!tvLogic.isOn()) return "Invalid channel or TV is OFF";
            int channel = tvLogic.getChannel();
            // Print on server side when this command is received
            System.out.println("Current channel: " + channel);
            return String.valueOf(channel);
        });
        handlers.put("SET CHANNEL", cmd -> {
            if (!tvLogic.isOn()) return "Invalid channel or TV is OFF";
            try {
                int channel = Integer.parseInt(cmd.split(" ")[2]);
                return tvLogic.setChannel(channel) ? "Channel set to " + channel : "Invalid channel or TV is OFF";
            } catch (Exception e) {
                return "Invalid channel number";
            }
        });
        handlers.put("CHANNEL UP", cmd -> {
            if (!tvLogic.isOn()) return "Invalid channel or TV is OFF";
            int current = tvLogic.getChannel();
            int max = tvLogic.getNumberOfChannels();
            int next = current == max ? 1 : current + 1;
            tvLogic.setChannel(next);
            return "Channel set to " + next;
        });

        handlers.put("CHANNEL DOWN", cmd -> {
            if (!tvLogic.isOn()) return "Invalid channel or TV is OFF";
            int current = tvLogic.getChannel();
            int max = tvLogic.getNumberOfChannels();
            int next = current == 1 ? max : current - 1;
            tvLogic.setChannel(next);
            return "Channel set to " + next;
        });
    }

    @Override
    public String process(String command) {
        String key = command.startsWith("SET CHANNEL") ? "SET CHANNEL" : command.toUpperCase();
        CommandHandler handler = handlers.get(key);
        return handler != null ? handler.handle(command) : "Unknown command";
    }

    public SmartTVLogic getSmartTVLogic() {
      return tvLogic;
    }
}