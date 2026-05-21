package lab6.server.registry;

import lab6.server.handlers.CommandHandler;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {
    private final Map<String, CommandHandler> handlers = new HashMap<>();

    public void register(String commandName, CommandHandler handler) {
        handlers.put(commandName, handler);
    }

    public CommandHandler getHandler(String commandName) {
        return handlers.get(commandName);
    }

    public boolean contains(String commandName) {
        return handlers.containsKey(commandName);
    }

    public Map<String, CommandHandler> getHandlers() {
        return Collections.unmodifiableMap(handlers);
    }
}
