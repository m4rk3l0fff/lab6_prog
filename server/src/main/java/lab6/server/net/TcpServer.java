package lab6.server.net;

import lab6.server.dispatcher.RequestDispatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;

public class TcpServer {
    private static final Logger logger = LoggerFactory.getLogger(TcpServer.class);
    private final int port;
    private final RequestDispatcher dispatcher;

    public TcpServer(int port, RequestDispatcher dispatcher) {
        this.port = port;
        this.dispatcher = dispatcher;
    }

    public void start() throws IOException {
        try (ServerSocketChannel serverChannel = ServerSocketChannel.open()) {
            serverChannel.bind(new InetSocketAddress(port));
            serverChannel.configureBlocking(false);
            logger.info("Ожидание подключений");

            while (true) {
                SocketChannel clientChannel = serverChannel.accept();
                if (clientChannel == null) {
                    sleep();
                    continue;
                }
                clientChannel.configureBlocking(false);
                logger.info("Новое подключение: {}", clientChannel.getRemoteAddress());
                new ClientSession(clientChannel, dispatcher).handle();
            }
        }
    }

    private void sleep() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
        }
    }
}
