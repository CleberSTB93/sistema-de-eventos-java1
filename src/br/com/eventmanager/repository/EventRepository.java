package br.com.eventmanager.repository;

import br.com.eventmanager.model.Event;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EventRepository {
    private final String FILE_PATH = "events.data";

    public void saveEvents(List<Event> events) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(events);
        } catch (IOException e) {
            System.err.println("Erro ao salvar os eventos no arquivo: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Event> loadEvents() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (List<Event>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar os eventos do arquivo: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}