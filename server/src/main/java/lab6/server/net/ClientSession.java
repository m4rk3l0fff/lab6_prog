package lab6.server.net;

import lab6.common.network.ChannelIO;
import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.dispatcher.RequestDispatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.channels.SocketChannel;

public class ClientSession {
    private static final Logger logger = LoggerFactory.getLogger(ClientSession.class);
    private final SocketChannel channel;
    private final RequestDispatcher dispatcher;

    public ClientSession(SocketChannel channel, RequestDispatcher dispatcher) {
        this.channel = channel;
        this.dispatcher = dispatcher;
    }

    public void handle() {
        try (SocketChannel socketChannel = channel) {
            Request request = ChannelIO.readObject(socketChannel, Request.class);
            logger.info("Получение запроса");
            logger.info("Имя команды: {}", request.getCommandName());
            Response response = dispatcher.dispatch(request);
            if (response.getStatus().name().equals("SUCCESS")) {
                logger.info("Успешное выполнение команды: {}", request.getCommandName());
            } else {
                logger.error("Ошибка выполнения команды {}: {}", request.getCommandName(), response.getMessage());
            }
            send(socketChannel, response);
        } catch (Exception e) {
            logger.error("Отключение клиента или ошибка сессии: {}", e.getMessage());
        } finally {
            logger.info("Отключение клиента");
        }
    }

    private void send(SocketChannel socketChannel, Response response) throws java.io.IOException {
        ChannelIO.writeObject(socketChannel, response);
        logger.info("Отправка ответа");
    }
}
