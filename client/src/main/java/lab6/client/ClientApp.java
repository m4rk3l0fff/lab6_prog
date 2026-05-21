package lab6.client;

import lab6.client.command.ClientCommandProcessor;
import lab6.client.command.RequestFactory;
import lab6.client.input.ElementBuilder;
import lab6.client.net.TcpClient;

import java.util.Scanner;

public class ClientApp {
    private static final String DEFAULT_HOST = "localhost";
    private static final int DEFAULT_PORT = 5555;

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : DEFAULT_HOST;
        int port = parsePort(args);

        try (Scanner scanner = new Scanner(System.in)) {
            ElementBuilder builder = new ElementBuilder(scanner);
            TcpClient tcpClient = new TcpClient(host, port);
            RequestFactory requestFactory = new RequestFactory(builder);
            ClientCommandProcessor processor = new ClientCommandProcessor(tcpClient, requestFactory, builder);

            boolean running = true;
            while (running) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                running = processor.executeLine(scanner.nextLine());
            }
        }
    }

    private static int parsePort(String[] args) {
        if (args.length < 2) {
            return DEFAULT_PORT;
        }
        try {
            return Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            return DEFAULT_PORT;
        }
    }
}
