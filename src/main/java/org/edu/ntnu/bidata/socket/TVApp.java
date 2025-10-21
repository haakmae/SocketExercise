package org.edu.ntnu.bidata.socket;

public class TVApp {
    public static void main(String[] args) {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 1238;
        int channelCount = 10; // You can make this configurable if needed

        try {
            TVServerTransport transport = new TcpServerTransport(port);
            Server server = new Server(channelCount, transport);

//            // Display current channel every 2 seconds
//            while (true) {
//                System.out.println("Current channel: " + server.getSmartTVLogic().getChannel());
//                Thread.sleep(2000);
//            }
            System.out.println("TV server started on port " + port);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}