package RedisServer.RedisResponse;

public class SimpleStringResponse implements RedisResponse {
    private final String value;

    public SimpleStringResponse(String value) {
        this.value = value;
    }

    @Override
    public String getValue() {
        return value;
    }

    @Override
    public <T> T accept(RedisResponseVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
