package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.common.models.Ticket;
import lab6.server.managers.CollectionManager;

public class InsertHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public InsertHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указан ключ для вставки.");
        }

        Ticket ticket = request.getTicket();
        if (ticket == null) {
            return Response.error("Не передан Ticket для вставки.");
        }

        try {
            Long key = Long.parseLong(argument.trim());
            collectionManager.insert(key, ticket);
            return Response.success("Элемент с ключом " + key + " успешно добавлен.");
        } catch (NumberFormatException e) {
            return Response.error("Ключ должен быть числом типа long.");
        }
    }
}
