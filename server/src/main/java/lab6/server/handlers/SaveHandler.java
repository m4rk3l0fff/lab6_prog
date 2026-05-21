package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.managers.CollectionManager;
import lab6.server.managers.FileManager;

public class SaveHandler implements CommandHandler {
    private final CollectionManager collectionManager;
    private final FileManager fileManager;

    public SaveHandler(CollectionManager collectionManager, FileManager fileManager) {
        this.collectionManager = collectionManager;
        this.fileManager = fileManager;
    }

    @Override
    public Response handle(Request request) {
        String message = fileManager.saveCollectionAndGetMessage(collectionManager);
        if (message.startsWith("Ошибка")) {
            return Response.error(message);
        }
        return Response.success(message);
    }
}
