package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.managers.CollectionManager;

public class RemoveAnyByEventHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public RemoveAnyByEventHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указано имя события.");
        }

        String eventName = argument.trim();
        collectionManager.removeAnyByEvent(eventName);
        return Response.success("Обработана команда удаления по событию: " + eventName);
    }
}
