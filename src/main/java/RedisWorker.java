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

            OutputStream outputStream = outputStream = clientSocket.getOutputStream();

            while (input.readLine() != null) {
                outputStream.write("+PONG\r\n".getBytes());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
