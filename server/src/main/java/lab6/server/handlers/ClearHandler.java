package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.managers.CollectionManager;

public class ClearHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public ClearHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        collectionManager.clear();
        return Response.success("Коллекция очищена.");
    }
}
