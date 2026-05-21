package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.managers.CollectionManager;

public class InfoHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public InfoHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        return Response.success(collectionManager.getInfo());
    }
}
