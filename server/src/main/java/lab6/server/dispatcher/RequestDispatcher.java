package lab6.server.dispatcher;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.handlers.CommandHandler;
import lab6.server.managers.HistoryManager;
import lab6.server.registry.CommandRegistry;

public class RequestDispatcher {
    private final CommandRegistry commandRegistry;
    private final HistoryManager historyManager;

    public RequestDispatcher(CommandRegistry commandRegistry, HistoryManager historyManager) {
        this.commandRegistry = commandRegistry;
        this.historyManager = historyManager;
    }

    public Response dispatch(Request request) {
        if (request == null || request.getCommandType() == null || request.getCommandName() == null || request.getCommandName().isBlank()) {
            return Response.error("Имя команды не указано.");
        }

        CommandHandler handler = commandRegistry.getHandler(request.getCommandName());
        if (handler == null) {
            return Response.error("Обработчик для команды не найден: " + request.getCommandName());
        }

        historyManager.add(request.getCommandName());
        return handler.handle(request);
    }
}
