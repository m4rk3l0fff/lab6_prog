package lab6.common.request;

import java.util.Arrays;

public enum CommandType {
    HELP("help"),
    INFO("info"),
    SHOW("show"),
    INSERT("insert"),
    UPDATE("update"),
    REMOVE_KEY("remove_key"),
    CLEAR("clear"),
    SAVE("save"),
    EXECUTE_SCRIPT("execute_script"),
    EXIT("exit"),
    REMOVE_LOWER("remove_lower"),
    REMOVE_ANY_BY_EVENT("remove_any_by_event"),
    REMOVE_ALL_BY_TYPE("remove_all_by_type"),
    FILTER_STARTS_WITH_NAME("filter_starts_with_name"),
    PRINT_FIELD_ASCENDING_PRICE("print_field_ascending_price"),
    HISTORY("history");

    private final String commandName;

    CommandType(String commandName) {
        this.commandName = commandName;
    }

    public String getCommandName() {
        return commandName;
    }

    public static CommandType fromCommandName(String commandName) {
        if (commandName == null) {
            return null;
        }
        return Arrays.stream(values())
                .filter(type -> type.commandName.equals(commandName))
                .findFirst()
                .orElse(null);
    }
}
