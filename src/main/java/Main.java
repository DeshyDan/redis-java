import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        System.out.println("Logs from your program will appear here!");

        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        ExecutorService executor = Executors.newCachedThreadPool();
        int port = 6379;
        try {
            serverSocket = new ServerSocket(port);

            serverSocket.setReuseAddress(true);

            while (true) {
                clientSocket = serverSocket.accept();
                System.out.println("Client  connection");

                executor.submit(new RedisWorker(clientSocket));
            }
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        } finally {
            try {
                if (clientSocket != null) {
                    clientSocket.close();
                }
                executor.shutdownNow();
            } catch (IOException e) {
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
}
