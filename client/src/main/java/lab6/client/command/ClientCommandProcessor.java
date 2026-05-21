package lab6.client.command;

import lab6.client.input.ElementBuilder;
import lab6.client.net.TcpClient;
import lab6.common.request.CommandType;
import lab6.common.request.Request;
import lab6.common.response.Response;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ClientCommandProcessor {
    private final TcpClient tcpClient;
    private final RequestFactory requestFactory;
    private final ElementBuilder builder;
    private final Set<String> openedScripts = new HashSet<>();

    public ClientCommandProcessor(TcpClient tcpClient, RequestFactory requestFactory, ElementBuilder builder) {
        this.tcpClient = tcpClient;
        this.requestFactory = requestFactory;
        this.builder = builder;
    }

    public boolean executeLine(String line) {
        if (line == null) {
            return true;
        }

        String trimmedLine = line.trim();
        if (trimmedLine.isEmpty()) {
            return true;
        }

        String[] parts = trimmedLine.split(" ", 2);
        String command = parts[0];
        String argument = parts.length > 1 ? parts[1] : "";

        if ("exit".equals(command)) {
            System.out.println("Завершение работы клиента.");
            return false;
        }

        if ("execute_script".equals(command)) {
            return executeScript(argument);
        }

        CommandType commandType = CommandType.fromCommandName(command);
        if (commandType == null || commandType == CommandType.EXIT || commandType == CommandType.EXECUTE_SCRIPT) {
            System.out.println("Неизвестная команда. Введите help.");
            return true;
        }

        try {
            Request request = requestFactory.create(command, argument);
            Response response = tcpClient.send(request);
            printResponse(response);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Сервер недоступен: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Ошибка чтения ответа сервера.");
        }
        return true;
    }

    private boolean executeScript(String path) {
        if (path == null || path.isBlank()) {
            System.out.println("Файл скрипта не указан.");
            return true;
        }

        File file = new File(path.trim());
        if (!file.exists()) {
            System.out.println("Файл не найден.");
            return true;
        }

        String absolutePath = file.getAbsolutePath();
        if (openedScripts.contains(absolutePath)) {
            System.out.println("Ошибка: Обнаружена рекурсия в скрипте " + path);
            return true;
        }

        openedScripts.add(absolutePath);
        Scanner previousScanner = builder.getScanner();
        try (Scanner scriptScanner = new Scanner(file)) {
            builder.setScanner(scriptScanner);
            System.out.println("Выполнение скрипта " + path + "...");
            while (scriptScanner.hasNextLine()) {
                if (!executeLine(scriptScanner.nextLine())) {
                    return false;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка доступа.");
        } finally {
            builder.setScanner(previousScanner);
            openedScripts.remove(absolutePath);
        }
        return true;
    }

    private void printResponse(Response response) {
        String text = response.getDisplayText();
        if (!text.isBlank()) {
            System.out.println(text);
        }
    }
}
