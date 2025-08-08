package RedisServer;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        ExecutorService executor = Executors.newCachedThreadPool();
        int port = 6379;
        try {
            serverSocket = new ServerSocket(port);

            serverSocket.setReuseAddress(true);

            while (true) {
                clientSocket = serverSocket.accept();
                System.out.println("Client  connected");

                executor.submit(new RedisWorker(clientSocket));
            }
        } catch (IOException e) {
            System.out.println("Error occurred while running: " + e.getMessage());
        } finally {
            try {
                if (serverSocket != null) {
                    serverSocket.close();
                }
                executor.shutdown();
            } catch (IOException e) {
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
}
