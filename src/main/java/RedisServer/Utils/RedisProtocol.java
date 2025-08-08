package RedisServer.Utils;


import RedisServer.RedisResponse.ArrayResponse;
import RedisServer.RedisResponse.RedisResponse;
import RedisServer.RedisResponse.SimpleStringResponse;

import java.util.ArrayList;
import java.util.List;

public class RedisProtocol {

    public static final byte ASTERISK_BYTE = '*';
    public static final byte DOLLAR_BYTE = '$';

    public static RedisResponse read(final RedisInputStream is) {
        return process(is);
    }

    private static RedisResponse process(RedisInputStream inputStream) {
        final byte dataType = inputStream.readByte();

        switch (dataType) {
            case ASTERISK_BYTE:
                return processMultiBulkReply(inputStream);
            case DOLLAR_BYTE:
                return processBulkReply(inputStream);
            default:
                throw new RuntimeException("Unknown dataType: " + (char) dataType);
        }
    }

    private static ArrayResponse processMultiBulkReply(final RedisInputStream is) {
        System.out.println("Processing Multi Bulk Reply");
        final int num = is.readIntCrLf();
        if (num == -1) return null;

        final List<RedisResponse> ret = new ArrayList<>(num);
        for (int i = 0; i < num; i++) {
            ret.add(process(is));
        }
        return new ArrayResponse(ret);
    }

    private static SimpleStringResponse processBulkReply(final RedisInputStream is) {
        System.out.println("Processing Bulk Reply");
        final int len = is.readIntCrLf();
        if (len == -1) {
            return null;
        }

        final byte[] read = new byte[len];
        int offset = 0;
        while (offset < len) {
            final int size = is.read(read, offset, (len - offset));
            if (size == -1) {
                throw new RuntimeException("It seems like server has closed the connection.");
            }
            offset += size;
        }

        // read 2 more bytes for the command delimiter
        is.readByte();
        is.readByte();

        return new SimpleStringResponse(new String(read));
    }
}
