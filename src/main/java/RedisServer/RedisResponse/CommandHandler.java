package RedisServer.RedisResponse;

import java.util.List;

public class CommandHandler {


    public static String evalCommand(List<RedisResponse> responses) {

        String commandType = responses.getFirst().getValue();

        switch (commandType.toUpperCase()) {
            case "ECHO":
                return echoHandler(responses.subList(1, responses.size()));
            case "PING":
                return pingHandler(responses);
            default:
                return null;

        }
    }

    private static String echoHandler(List<RedisResponse> responses) {
        StringBuilder serialized = new StringBuilder();

        for (RedisResponse response : responses) {
            int length = response.getValue().length();
            serialized.append("$")
                    .append(length)
                    .append("\r\n")
                    .append(response.getValue())
                    .append("\r\n");
        }

        return serialized.toString();
    }

    private static String pingHandler(List<RedisResponse> responses) {
        StringBuilder serialized = new StringBuilder();

        for (RedisResponse response : responses) {
            serialized.append("+PONG")
                    .append("\r\n");
        }

        return serialized.toString();
    }
}
