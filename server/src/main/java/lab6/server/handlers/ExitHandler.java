package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;

public class ExitHandler implements CommandHandler {
    @Override
    public Response handle(Request request) {
        return Response.success("Завершение работы программы.");
    }
}
