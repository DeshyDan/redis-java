package RedisServer.RedisResponse;

import java.util.List;

public class ArrayResponse implements RedisResponse {
    private final List<RedisResponse> responses;

    public ArrayResponse(List<RedisResponse> responses) {
        this.responses = responses;
    }

    public List<RedisResponse> getResponses() {
        return responses;
    }

    @Override
    public String getValue() {
        StringBuilder stringBuilder = new StringBuilder();

        for (RedisResponse response : responses) {
            stringBuilder.append(response.getValue()).append(" ");

        }
        return stringBuilder.toString();
    }

    @Override
    public <T> T accept(RedisResponseVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
