package br.com.eventmanager.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

public class Event implements Serializable, Comparable<Event> {
    private static final long serialVersionUID = 1L;
    private static final AtomicLong idGenerator = new AtomicLong(1);

    private final long id;
    private String name;
    private String address;
    private Category category;
    private LocalDateTime dateTime;
    private String description;
    private Set<Long> attendeesIds;

    public Event(String name, String address, Category category, LocalDateTime dateTime, String description) {
        this.id = idGenerator.getAndIncrement();
        this.name = name;
        this.address = address;
        this.category = category;
        this.dateTime = dateTime;
        this.description = description;
        this.attendeesIds = new HashSet<>();
    }

    // Getters
    public long getId() { return id; }
    public String getName() { return name; }
    public LocalDateTime getDateTime() { return dateTime; }
    public Set<Long> getAttendeesIds() { return attendeesIds; }

    // Métodos para gerenciar participantes
    public void addAttendee(long userId) {
        this.attendeesIds.add(userId);
    }

    public void removeAttendee(long userId) {
        this.attendeesIds.remove(userId);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");
        return String.format(
                "ID: %d | %s\n" +
                        "  Categoria: %s\n" +
                        "  Data/Hora: %s\n" +
                        "  Local: %s\n" +
                        "  Descrição: %s\n" +
                        "  Participantes: %d",
                id, name.toUpperCase(), category.getDescription(), dateTime.format(formatter), address, description, attendeesIds.size()
        );
    }

    @Override
    public int compareTo(Event other) {
        return this.getDateTime().compareTo(other.getDateTime());
    }
}