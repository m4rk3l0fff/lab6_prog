package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;

public class HelpHandler implements CommandHandler {
    private static final String HELP_MESSAGE =
            "Команды: help, info, show, insert key, update id, remove_key key, clear, save, execute_script file, exit, remove_lower, remove_any_by_event event, remove_all_by_type type, filter_starts_with_name name, print_field_ascending_price, history";

    @Override
    public Response handle(Request request) {
        return Response.success(HELP_MESSAGE);
    }
}
