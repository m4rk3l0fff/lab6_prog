package lab6.server;

import lab6.server.dispatcher.RequestDispatcher;
import lab6.server.handlers.ClearHandler;
import lab6.server.handlers.FilterStartsWithNameHandler;
import lab6.server.handlers.HelpHandler;
import lab6.server.handlers.HistoryHandler;
import lab6.server.handlers.InfoHandler;
import lab6.server.handlers.InsertHandler;
import lab6.server.handlers.PrintFieldAscendingPriceHandler;
import lab6.server.handlers.RemoveAllByTypeHandler;
import lab6.server.handlers.RemoveAnyByEventHandler;
import lab6.server.handlers.RemoveKeyHandler;
import lab6.server.handlers.RemoveLowerHandler;
import lab6.server.handlers.SaveHandler;
import lab6.server.handlers.ShowHandler;
import lab6.server.handlers.UpdateHandler;
import lab6.server.managers.CollectionManager;
import lab6.server.managers.FileManager;
import lab6.server.managers.HistoryManager;
import lab6.server.net.TcpServer;
import lab6.server.registry.CommandRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class ServerApp {
    private static final Logger logger = LoggerFactory.getLogger(ServerApp.class);
    private static final String DEFAULT_FILE = "data/test_data.csv";
    private static final int DEFAULT_PORT = 5555;

    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : DEFAULT_FILE;
        int port = parsePort(args);
        CollectionManager collectionManager = new CollectionManager();
        FileManager fileManager = new FileManager(filePath);
        HistoryManager historyManager = new HistoryManager();

        logger.info("Старт сервера");
        logger.info("Порт сервера: {}", port);
        logger.info("Путь к файлу коллекции: {}", filePath);

        try {
            int loaded = fileManager.loadCollection(collectionManager);
            logger.info("Загрузка коллекции завершена, элементов: {}", loaded);
        } catch (Exception e) {
            logger.error("Ошибка загрузки коллекции: {}", e.getMessage());
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.info("Сохранение коллекции");
            logger.info(fileManager.saveCollectionAndGetMessage(collectionManager));
            logger.info("Завершение сервера");
        }));

        CommandRegistry registry = buildCommandRegistry(collectionManager, fileManager, historyManager);
        RequestDispatcher dispatcher = new RequestDispatcher(registry, historyManager);
        TcpServer server = new TcpServer(port, dispatcher);

        try {
            server.start();
        } catch (IOException e) {
            logger.error("Ошибка выполнения сервера: {}", e.getMessage());
        } finally {
            logger.info("Сохранение коллекции");
            logger.info(fileManager.saveCollectionAndGetMessage(collectionManager));
            logger.info("Завершение сервера");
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

    private static CommandRegistry buildCommandRegistry(CollectionManager cm, FileManager fm, HistoryManager historyManager) {
        CommandRegistry commandRegistry = new CommandRegistry();
        commandRegistry.register("help", new HelpHandler());
        commandRegistry.register("info", new InfoHandler(cm));
        commandRegistry.register("show", new ShowHandler(cm));
        commandRegistry.register("clear", new ClearHandler(cm));
        commandRegistry.register("remove_key", new RemoveKeyHandler(cm));
        commandRegistry.register("print_field_ascending_price", new PrintFieldAscendingPriceHandler(cm));
        commandRegistry.register("filter_starts_with_name", new FilterStartsWithNameHandler(cm));
        commandRegistry.register("remove_any_by_event", new RemoveAnyByEventHandler(cm));
        commandRegistry.register("remove_all_by_type", new RemoveAllByTypeHandler(cm));
        commandRegistry.register("save", new SaveHandler(cm, fm));
        commandRegistry.register("history", new HistoryHandler(historyManager));
        commandRegistry.register("insert", new InsertHandler(cm));
        commandRegistry.register("update", new UpdateHandler(cm));
        commandRegistry.register("remove_lower", new RemoveLowerHandler(cm));
        return commandRegistry;
    }
}
