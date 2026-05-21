package lab6.server.managers;

import java.util.LinkedList;
import java.util.List;

public class HistoryManager {
    private final int limit;
    private final LinkedList<String> history = new LinkedList<>();

    public HistoryManager() {
        this(5);
    }

    public HistoryManager(int limit) {
        this.limit = limit;
    }

    public void add(String commandName) {
        if (commandName == null || commandName.isBlank()) {
            return;
        }
        if (history.size() >= limit) {
            history.removeFirst();
        }
        history.add(commandName);
    }

    public List<String> getHistory() {
        return List.copyOf(history);
    }

    public void clear() {
        history.clear();
    }
}
