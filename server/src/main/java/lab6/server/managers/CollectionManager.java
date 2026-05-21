package lab6.server.managers;

import lab6.common.models.Ticket;
import lab6.common.models.TicketType;
import lab6.common.models.Event;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class CollectionManager {
    private LinkedHashMap<Long, Ticket> collection = new LinkedHashMap<>();
    private final LocalDateTime initializationDate = LocalDateTime.now();

    public void load(Long key, Ticket ticket) {
        collection.put(key, ticket);
    }

    public void insert(Long key, Ticket ticket) {
        collection.put(key, prepareNewTicket(ticket));
    }

    public void clear() { collection.clear(); }

    public void remove(Long key) { collection.remove(key); }

    public String getInfo() {
        return "Тип: LinkedHashMap, Дата инициализации: " + initializationDate + ", Количество элементов: " + collection.size();
    }

    public LinkedHashMap<Long, Ticket> getMap() { return collection; }

    public void removeLower(Ticket threshold) {
        collection.entrySet().removeIf(entry -> entry.getValue().compareTo(threshold) < 0);
    }

    public void removeAnyByEvent(String eventName) {
        collection.entrySet().stream()
                .filter(entry -> entry.getValue().getEvent() != null)
                .filter(entry -> entry.getValue().getEvent().getName().equals(eventName))
                .map(Map.Entry::getKey)
                .findFirst()
                .ifPresent(collection::remove);
    }

    public List<Ticket> filterByPrefix(String prefix) {
        return collection.values().stream()
                .filter(t -> t.getName().startsWith(prefix))
                .collect(Collectors.toList());
    }

    public List<Float> getSortedPrices() {
        return collection.values().stream()
                .map(Ticket::getPrice)
                .sorted()
                .collect(Collectors.toList());
    }

    public boolean update(Long id, Ticket newTicket) {
        return collection.entrySet().stream()
                .filter(entry -> entry.getValue().getId().equals(id))
                .findFirst()
                .map(entry -> {
                    collection.put(entry.getKey(), prepareUpdatedTicket(id, newTicket, entry.getValue().getCreationDate()));
                    return true;
                })
                .orElse(false);
    }

    public long nextTicketId() {
        return collection.values().stream()
                .map(Ticket::getId)
                .filter(Objects::nonNull)
                .max(Long::compareTo)
                .orElse(0L) + 1;
    }

    public long nextEventId() {
        return collection.values().stream()
                .map(Ticket::getEvent)
                .filter(Objects::nonNull)
                .map(Event::getId)
                .max(Long::compareTo)
                .orElse(0L) + 1;
    }

    private Ticket prepareNewTicket(Ticket ticket) {
        Event event = prepareEvent(ticket.getEvent());
        return ticket.withIdentity(nextTicketId(), LocalDate.now(), event);
    }

    private Ticket prepareUpdatedTicket(Long id, Ticket ticket, LocalDate creationDate) {
        Event event = prepareEvent(ticket.getEvent());
        return ticket.withIdentity(id, creationDate, event);
    }

    private Event prepareEvent(Event event) {
        if (event == null) {
            return null;
        }
        return event.withId(nextEventId());
    }

    public void removeLowerKey(Long key) {
        collection.keySet().removeIf(k -> k < key);
    }

    public void removeAllByType(TicketType type) {
        collection.values().removeIf(t -> t.getType() == type);
    }
}
