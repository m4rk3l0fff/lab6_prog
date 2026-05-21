package lab6.common.models;

import java.io.Serializable;

public class Event implements Serializable {
    private static final long serialVersionUID = 1L;

    private long id;
    private String name;
    private long ticketsCount;
    private EventType eventType;

    public Event(long id, String name, long ticketsCount, EventType eventType) {
        this.id = id;
        this.name = name;
        this.ticketsCount = ticketsCount;
        this.eventType = eventType;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public long getTicketsCount() { return ticketsCount; }
    public EventType getEventType() { return eventType; }

    public Event withId(long id) {
        return new Event(id, name, ticketsCount, eventType);
    }

    @Override
    public String toString() { return String.format("%s (ID:%d, Count:%d)", name, id, ticketsCount); }
}
