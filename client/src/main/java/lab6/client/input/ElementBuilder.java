package lab6.client.input;

import lab6.common.models.Coordinates;
import lab6.common.models.Event;
import lab6.common.models.EventType;
import lab6.common.models.Ticket;
import lab6.common.models.TicketType;

import java.util.Scanner;

public class ElementBuilder {
    private Scanner scanner;

    public ElementBuilder(Scanner scanner) {
        this.scanner = scanner;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    public Ticket build(Long id) {
        String name = askString("Введите имя билета:", false);
        long x = askLong("Введите X (long, > -618):", -617, Long.MAX_VALUE);
        int y = askInt("Введите Y (int):", Integer.MIN_VALUE, Integer.MAX_VALUE);
        float price = askFloat("Введите цену (float, > 0):", 0.01f, Float.MAX_VALUE);

        System.out.println("Доступные типы: VIP, USUAL, BUDGETARY, CHEAP");
        String typeStr = askString("Введите тип (или пустую строку для null):", true);
        TicketType type = parseTicketType(typeStr);

        Event event = buildEvent();
        return new Ticket(id, name, new Coordinates(x, y), price, type, event);
    }

    private Event buildEvent() {
        String eventName = askString("Введите имя события (или пустую строку для null):", true);
        if (eventName == null) {
            return null;
        }

        long eventTicketsCount = askLong("Введите количество билетов события (> 0):", 1, Long.MAX_VALUE);
        System.out.println("Доступные типы событий: CONCERT, E_SPORTS, OPERA, THEATRE_PERFORMANCE");
        String eventTypeStr = askString("Введите тип события:", false);
        EventType eventType = parseEventType(eventTypeStr);
        return new Event(System.currentTimeMillis(), eventName, eventTicketsCount, eventType);
    }

    private String askString(String msg, boolean nullable) {
        System.out.println(msg);
        if (!scanner.hasNextLine()) {
            throw new IllegalArgumentException("ввод прерван");
        }

        String in = scanner.nextLine().trim();
        if (in.isEmpty()) {
            if (nullable) {
                return null;
            }
            throw new IllegalArgumentException("строка не должна быть пустой");
        }
        return in;
    }

    private long askLong(String msg, long min, long max) {
        System.out.println(msg);
        if (!scanner.hasNextLine()) {
            throw new IllegalArgumentException("ввод прерван");
        }

        try {
            long val = Long.parseLong(scanner.nextLine().trim());
            if (val < min || val > max) {
                throw new IllegalArgumentException("значение long вне допустимого диапазона");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ожидалось число типа long");
        }
    }

    private int askInt(String msg, int min, int max) {
        System.out.println(msg);
        if (!scanner.hasNextLine()) {
            throw new IllegalArgumentException("ввод прерван");
        }

        try {
            int val = Integer.parseInt(scanner.nextLine().trim());
            if (val < min || val > max) {
                throw new IllegalArgumentException("значение int вне допустимого диапазона");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ожидалось число типа int");
        }
    }

    private float askFloat(String msg, float min, float max) {
        System.out.println(msg);
        if (!scanner.hasNextLine()) {
            throw new IllegalArgumentException("ввод прерван");
        }

        try {
            float val = Float.parseFloat(scanner.nextLine().trim());
            if (val < min || val > max) {
                throw new IllegalArgumentException("значение float вне допустимого диапазона");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ожидалось число типа float");
        }
    }

    private TicketType parseTicketType(String typeStr) {
        if (typeStr == null) {
            return null;
        }

        try {
            return TicketType.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("ожидался корректный тип билета");
        }
    }

    private EventType parseEventType(String typeStr) {
        try {
            return EventType.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("ожидался корректный тип события");
        }
    }
}
