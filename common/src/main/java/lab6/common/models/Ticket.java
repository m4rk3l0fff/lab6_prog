package lab6.common.models;

import java.io.Serializable;
import java.time.LocalDate;

public class Ticket implements Comparable<Ticket>, Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private Coordinates coordinates;
    private java.time.LocalDate creationDate;
    private float price;
    private TicketType type;
    private Event event;

    public Ticket(Long id, String name, Coordinates coordinates, float price, TicketType type, Event event) {
        this(id, name, coordinates, LocalDate.now(), price, type, event);
    }

    public Ticket(Long id, String name, Coordinates coordinates, LocalDate creationDate, float price, TicketType type, Event event) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.price = price;
        this.type = type;
        this.event = event;
    }

    @Override
    public int compareTo(Ticket other) {
        return Float.compare(this.price, other.price);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public float getPrice() { return price; }
    public Event getEvent() { return event; }
    public Coordinates getCoordinates() { return coordinates; }
    public TicketType getType() { return type; }
    public LocalDate getCreationDate() { return creationDate; }

    public Ticket withIdentity(Long id, LocalDate creationDate, Event event) {
        return new Ticket(id, name, coordinates, creationDate, price, type, event);
    }

    @Override
    public String toString() {
        return String.format("Ticket[ID:%d, Name:%s, Price:%.2f, Type:%s, Event:%s]",
                id, name, price, type, (event != null ? event.getName() : "None"));
    }
}
