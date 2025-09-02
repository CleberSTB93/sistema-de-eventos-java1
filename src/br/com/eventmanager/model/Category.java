package br.com.eventmanager.model;

public enum Category {
    FESTA("Festa"),
    ESPORTIVO("Evento Esportivo"),
    SHOW("Show"),
    CONFERENCIA("Conferência"),
    TEATRO("Peça de Teatro"),
    OUTRO("Outro");

    private final String description;

    Category(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}