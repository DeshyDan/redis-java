package RedisServer.RedisResponse;

public class ResponseSerializer implements RedisResponseVisitor<String> {


    @Override
    public String visit(ArrayResponse arrayResponse) {
        System.out.println("Serializing Array Response");
        return CommandHandler.evalCommand(arrayResponse.getResponses());

    }

    @Override
    public String visit(SimpleStringResponse simpleStringResponse) {
        return "+" + simpleStringResponse.getValue() + "\r\n";
    }
}
