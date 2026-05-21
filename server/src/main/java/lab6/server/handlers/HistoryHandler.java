package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;
import lab6.server.managers.HistoryManager;

import java.util.stream.Collectors;

public class HistoryHandler implements CommandHandler {
    private final HistoryManager historyManager;

    public HistoryHandler(HistoryManager historyManager) {
        this.historyManager = historyManager;
    }

    @Override
    public Response handle(Request request) {
        String history = historyManager.getHistory().stream()
                .collect(Collectors.joining(System.lineSeparator()));
        if (history.isBlank()) {
            return Response.success("История команд пуста.");
        }
        return Response.success(history);
    }
}
