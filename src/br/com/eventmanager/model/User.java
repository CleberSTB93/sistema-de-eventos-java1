package br.com.eventmanager.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final AtomicLong idGenerator = new AtomicLong(1);

    private final long id;
    private String name;
    private String email;
    private String city;
    private Set<Long> attendedEventsIds;

    public User(String name, String email, String city) {
        this.id = idGenerator.getAndIncrement();
        this.name = name;
        this.email = email;
        this.city = city;
        this.attendedEventsIds = new HashSet<>();
    }

    // Getters
    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Set<Long> getAttendedEventsIds() { return attendedEventsIds; }

    // Métodos para gerenciar participação em eventos
    public void addEventId(long eventId) {
        this.attendedEventsIds.add(eventId);
    }

    public void removeEventId(long eventId) {
        this.attendedEventsIds.remove(eventId);
    }

    @Override
    public String toString() {
        return "Usuário [ID=" + id + ", Nome=" + name + ", Email=" + email + ", Cidade=" + city + "]";
    }
}