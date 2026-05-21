package lab6.client.command;

import lab6.client.input.ElementBuilder;
import lab6.common.request.CommandType;
import lab6.common.request.Request;

public class RequestFactory {
    private final ElementBuilder builder;

    public RequestFactory(ElementBuilder builder) {
        this.builder = builder;
    }

    public Request create(String command, String argument) {
        CommandType commandType = CommandType.fromCommandName(command);
        if (commandType == null) {
            throw new IllegalArgumentException("Неизвестная команда. Введите help.");
        }

        return switch (commandType) {
            case INSERT -> new Request(commandType, argument, builder.build(0L));
            case UPDATE -> new Request(commandType, argument, builder.build(parseLongArgument(argument, "ID должен быть числом типа long.")));
            case REMOVE_LOWER -> new Request(commandType, argument, builder.build(0L));
            default -> new Request(commandType, argument);
        };
    }

    private long parseLongArgument(String argument, String message) {
        try {
            return Long.parseLong(argument.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(message);
        }
    }
}
