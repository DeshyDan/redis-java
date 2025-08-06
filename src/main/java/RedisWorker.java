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
        OutputStream outputStream = null;
        try {
            outputStream = clientSocket.getOutputStream();
            outputStream.write("+PONG\r\n".getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
