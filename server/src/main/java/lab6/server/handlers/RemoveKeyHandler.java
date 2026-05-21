package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.managers.CollectionManager;

public class RemoveKeyHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public RemoveKeyHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указан ключ для удаления.");
        }

        try {
            Long key = Long.parseLong(argument.trim());
            collectionManager.remove(key);
            return Response.success("Элемент с ключом " + key + " удален.");
        } catch (NumberFormatException e) {
            return Response.error("Ключ должен быть числом типа long.");
        }
    }
}
