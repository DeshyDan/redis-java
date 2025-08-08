package RedisServer.RedisResponse;

public interface RedisResponse {
    String getValue();

    <T> T accept(RedisResponseVisitor<T> visitor);

}
