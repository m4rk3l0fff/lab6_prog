package lab6.server.handlers;

import lab6.common.request.Request;
import lab6.common.response.Response;

public interface CommandHandler {
    Response handle(Request request);
}
