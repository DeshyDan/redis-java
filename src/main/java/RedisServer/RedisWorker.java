package RedisServer;

import RedisServer.RedisResponse.RedisResponse;
import RedisServer.RedisResponse.ResponseSerializer;
import RedisServer.Utils.RedisInputStream;
import RedisServer.Utils.RedisProtocol;

import java.io.IOException;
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
            RedisInputStream inputStream = new RedisInputStream(clientSocket.getInputStream());
            OutputStream outputStream = clientSocket.getOutputStream();

            RedisResponse response = RedisProtocol.read(inputStream);

            String serialized = response.accept(new ResponseSerializer());

            System.out.println("Send message to client: " + serialized);
            outputStream.write(serialized.getBytes());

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
