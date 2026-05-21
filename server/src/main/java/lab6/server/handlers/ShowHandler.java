package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.common.models.Ticket;
import lab6.server.managers.CollectionManager;

import java.util.stream.Collectors;

public class ShowHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public ShowHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String payload = collectionManager.getMap().values().stream()
                .map(Ticket::toString)
                .collect(Collectors.joining(System.lineSeparator()));
        return Response.success(payload);
    }
}
