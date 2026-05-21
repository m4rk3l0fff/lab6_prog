package lab6.server.handlers;

import lab6.common.models.TicketType;
import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.managers.CollectionManager;

public class RemoveAllByTypeHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public RemoveAllByTypeHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указан тип билета.");
        }

        try {
            TicketType type = TicketType.valueOf(argument.trim().toUpperCase());
            collectionManager.removeAllByType(type);
            return Response.success("Удалены элементы с типом " + type + ".");
        } catch (IllegalArgumentException e) {
            return Response.error("Неизвестный тип билета.");
        }
    }
}
