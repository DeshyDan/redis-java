package RedisServer.RedisResponse;

public interface RedisResponseVisitor<T>{
    T visit(ArrayResponse arrayResponse);
    T visit(SimpleStringResponse simpleStringResponse);
}
