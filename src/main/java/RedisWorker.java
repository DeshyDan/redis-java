import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;

public class RedisWorker implements Runnable {
    private final Socket clientSocket;

    public RedisWorker(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            OutputStream outputStream = clientSocket.getOutputStream();
            String line;
            while ((line = input.readLine()) != null) {
                System.out.println("Received: " + line);

                if (line.equals("PING")) {
                    outputStream.write("+PONG\r\n".getBytes());
                    outputStream.flush();
                    System.out.println("Sent PONG");
                }
            }
        } catch (IOException e) {
            System.out.println("Error in RedisWorker: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.out.println("Error closing client socket: " + e.getMessage());
            }
        }
    }
}
