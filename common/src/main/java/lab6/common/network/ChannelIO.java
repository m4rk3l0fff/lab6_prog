package lab6.common.network;

import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public final class ChannelIO {
    private static final int HEADER_SIZE = Integer.BYTES;
    private static final int MAX_MESSAGE_SIZE = 10 * 1024 * 1024;

    private ChannelIO() {
    }

    public static void writeObject(SocketChannel channel, Serializable object) throws IOException {
        byte[] payload = ObjectSerializer.serialize(object);
        if (payload.length == 0 || payload.length > MAX_MESSAGE_SIZE) {
            throw new IOException("Недопустимый размер сообщения.");
        }

        ByteBuffer buffer = ByteBuffer.allocate(HEADER_SIZE + payload.length);
        buffer.putInt(payload.length);
        buffer.put(payload);
        buffer.flip();

        while (buffer.hasRemaining()) {
            int written = channel.write(buffer);
            if (written == 0) {
                waitForChannel();
            }
        }
    }

    public static <T> T readObject(SocketChannel channel, Class<T> type) throws IOException, ClassNotFoundException {
        ByteBuffer header = ByteBuffer.allocate(HEADER_SIZE);
        readFully(channel, header);
        header.flip();

        int length = header.getInt();
        if (length <= 0 || length > MAX_MESSAGE_SIZE) {
            throw new IOException("Недопустимый размер сообщения.");
        }

        ByteBuffer payload = ByteBuffer.allocate(length);
        readFully(channel, payload);
        return ObjectSerializer.deserialize(payload.array(), type);
    }

    private static void readFully(SocketChannel channel, ByteBuffer buffer) throws IOException {
        while (buffer.hasRemaining()) {
            int read = channel.read(buffer);
            if (read == -1) {
                throw new EOFException("Соединение закрыто.");
            }
            if (read == 0) {
                waitForChannel();
            }
        }
    }

    private static void waitForChannel() throws IOException {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw new IOException("Операция прервана.", e);
        }
    }
}
