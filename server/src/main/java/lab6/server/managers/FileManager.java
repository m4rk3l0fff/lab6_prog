package lab6.server.managers;

import lab6.common.models.Coordinates;
import lab6.common.models.Event;
import lab6.common.models.EventType;
import lab6.common.models.Ticket;
import lab6.common.models.TicketType;
import java.io.*;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class FileManager {
    private final String path;

    public FileManager(String path) { this.path = path; }

    public int loadCollection(CollectionManager cm) throws IOException {
        int loaded = 0;
        try (InputStreamReader isr = new InputStreamReader(new FileInputStream(path))) {
            Scanner sc = new Scanner(isr);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                cm.load(parseKey(parts), parseTicket(parts));
                loaded++;
            }
        }
        return loaded;
    }

    public String saveCollectionAndGetMessage(CollectionManager cm) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<Long, Ticket> entry : cm.getMap().entrySet()) {
                Ticket t = entry.getValue();
                Event event = t.getEvent();
                String line = String.format(Locale.US, "%d;%d;%s;%s;%d;%d;%f;%s;%s;%s;%s;%s",
                        entry.getKey(),
                        t.getId(),
                        t.getName(),
                        t.getCreationDate(),
                        t.getCoordinates().getX(),
                        t.getCoordinates().getY(),
                        t.getPrice(),
                        t.getType() == null ? "null" : t.getType().toString(),
                        event == null ? "null" : String.valueOf(event.getId()),
                        event == null ? "null" : event.getName(),
                        event == null ? "null" : String.valueOf(event.getTicketsCount()),
                        event == null ? "null" : event.getEventType().toString());
                writer.write(line);
                writer.newLine();
            }
            return "Коллекция успешно сохранена.";
        } catch (IOException e) {
            return "Ошибка при сохранении в файл.";
        }
    }

    public String getPath() {
        return path;
    }

    private Event parseEvent(String[] parts) {
        if (parts.length < 12 || parts[8].equals("null")) {
            return null;
        }

        return new Event(
                Long.parseLong(parts[8]),
                parts[9],
                Long.parseLong(parts[10]),
                EventType.valueOf(parts[11])
        );
    }

    private Long parseKey(String[] parts) {
        if (parts.length >= 8) {
            return Long.parseLong(parts[0]);
        }
        return Long.parseLong(parts[0]);
    }

    private Ticket parseTicket(String[] parts) {
        if (parts.length >= 12) {
            Long id = Long.parseLong(parts[1]);
            String name = parts[2];
            LocalDate creationDate = LocalDate.parse(parts[3]);
            Coordinates coordinates = new Coordinates(Long.parseLong(parts[4]), Integer.parseInt(parts[5]));
            float price = Float.parseFloat(parts[6].replace(',', '.'));
            TicketType type = parts[7].equals("null") ? null : TicketType.valueOf(parts[7]);
            Event event = parseEvent(parts);
            return new Ticket(id, name, coordinates, creationDate, price, type, event);
        }

        Long id = Long.parseLong(parts[0]);
        String name = parts[1];
        Coordinates coordinates = new Coordinates(Long.parseLong(parts[2]), Integer.parseInt(parts[3]));
        float price = Float.parseFloat(parts[4].replace(',', '.'));
        TicketType type = parts[5].equals("null") ? null : TicketType.valueOf(parts[5]);
        return new Ticket(id, name, coordinates, price, type, null);
    }
}
