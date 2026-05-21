package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.common.models.Ticket;
import lab6.server.managers.CollectionManager;

public class RemoveLowerHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public RemoveLowerHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        Ticket threshold = request.getTicket();
        if (threshold == null) {
            return Response.error("Не передан Ticket для удаления меньших элементов.");
        }

        collectionManager.removeLower(threshold);
        return Response.success("Удалены элементы, меньшие заданного.");
    }
}
