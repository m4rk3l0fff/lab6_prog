package lab6.client.net;

import lab6.common.network.ChannelIO;
import lab6.common.request.Request;
import lab6.common.response.Response;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.SocketChannel;

public class TcpClient {
    private final String host;
    private final int port;

    public TcpClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public Response send(Request request) throws IOException, ClassNotFoundException {
        try (SocketChannel channel = SocketChannel.open()) {
            channel.configureBlocking(false);
            channel.connect(new InetSocketAddress(host, port));
            while (!channel.finishConnect()) {
                sleep();
            }
            ChannelIO.writeObject(channel, request);
            return ChannelIO.readObject(channel, Response.class);
        }
    }

    private void sleep() {
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
        }
    }
}
