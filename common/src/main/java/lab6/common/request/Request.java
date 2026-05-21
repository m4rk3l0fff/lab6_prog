package lab6.common.request;

import lab6.common.models.Ticket;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Request implements Serializable {
    private static final long serialVersionUID = 1L;

    private final CommandType commandType;
    private final String argument;
    private final Ticket ticket;
    private final Map<String, Serializable> data;

    public Request(CommandType commandType) {
        this(commandType, "", null, Collections.emptyMap());
    }

    public Request(CommandType commandType, String argument) {
        this(commandType, argument, null, Collections.emptyMap());
    }

    public Request(CommandType commandType, String argument, Ticket ticket) {
        this(commandType, argument, ticket, Collections.emptyMap());
    }

    public Request(CommandType commandType, String argument, Ticket ticket, Map<String, Serializable> data) {
        this.commandType = commandType;
        this.argument = argument;
        this.ticket = ticket;
        this.data = data == null ? Collections.emptyMap() : new HashMap<>(data);
    }

    public CommandType getCommandType() {
        return commandType;
    }

    public String getCommandName() {
        return commandType == null ? null : commandType.getCommandName();
    }

    public String getArgument() {
        return argument == null ? "" : argument;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public Map<String, Serializable> getData() {
        return Collections.unmodifiableMap(data);
    }
}
