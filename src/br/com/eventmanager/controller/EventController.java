package br.com.eventmanager.controller;

import br.com.eventmanager.model.Event;
import br.com.eventmanager.model.User;
import br.com.eventmanager.repository.EventRepository;
import br.com.eventmanager.view.ConsoleView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EventController {
    private final ConsoleView view;
    private final EventRepository repository;
    private List<Event> events;
    private List<User> users;
    private User currentUser;

    public EventController() {
        this.view = new ConsoleView();
        this.repository = new EventRepository();
        this.events = repository.loadEvents();
        this.users = new ArrayList<>();
        this.currentUser = null;
    }

    public void start() {
        while (true) {
            int choice = view.displayMainMenu();
            switch (choice) {
                case 1:
                    handleLogin();
                    break;
                case 2:
                    handleCreateUser();
                    break;
                case 0:
                    view.showMessage("Obrigado por usar o sistema. Até logo!");
                    return;
                default:
                    view.showMessage("Opção inválida. Tente novamente.");
            }
            if (currentUser != null) {
                runEventsMenu();
            }
        }
    }

    private void handleLogin() {
        String email = view.getLoginEmail();
        Optional<User> foundUser = users.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();

        if (foundUser.isPresent()) {
            currentUser = foundUser.get();
            view.showMessage("Login bem-sucedido! Bem-vindo(a), " + currentUser.getName() + ".");
        } else {
            view.showMessage("Usuário não encontrado. Por favor, crie um novo usuário.");
        }
    }

    private void handleCreateUser() {
        User newUser = view.getNewUserDetails();
        if (users.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(newUser.getEmail()))) {
            view.showMessage("Este e-mail já está cadastrado. Tente fazer o login.");
            return;
        }
        users.add(newUser);
        view.showMessage("Usuário " + newUser.getName() + " cadastrado com sucesso!");
    }

    private void runEventsMenu() {
        while (true) {
            int choice = view.displayEventsMenu(currentUser.getName());
            switch (choice) {
                case 1:
                    listUpcomingEvents();
                    break;
                case 2:
                    listHappeningNowEvents();
                    break;
                case 3:
                    listPastEvents();
                    break;
                case 4:
                    createEvent();
                    break;
                case 5:
                    joinEvent();
                    break;
                case 6:
                    viewMyEvents();
                    break;
                case 7:
                    cancelParticipation();
                    break;
                case 0:
                    currentUser = null;
                    view.showMessage("Você foi deslogado.");
                    return;
                default:
                    view.showMessage("Opção inválida. Tente novamente.");
            }
        }
    }

    private void createEvent() {
        Event newEvent = view.getNewEventDetails();
        events.add(newEvent);
        saveEvents();
        view.showMessage("Evento '" + newEvent.getName() + "' criado com sucesso!");
    }

    private void listUpcomingEvents() {
        LocalDateTime now = LocalDateTime.now();
        List<Event> upcoming = events.stream()
                .filter(e -> e.getDateTime().isAfter(now))
                .sorted()
                .collect(Collectors.toList());
        view.displayEvents(upcoming, "Próximos Eventos");
    }

    private void listHappeningNowEvents() {
        LocalDateTime now = LocalDateTime.now();
        List<Event> happeningNow = events.stream()
                .filter(e -> e.getDateTime().isBefore(now) && e.getDateTime().toLocalDate().equals(now.toLocalDate()))
                .sorted()
                .collect(Collectors.toList());
        view.displayEvents(happeningNow, "Eventos Acontecendo Agora");
    }

    private void listPastEvents() {
        LocalDateTime now = LocalDateTime.now();
        List<Event> past = events.stream()
                .filter(e -> e.getDateTime().isBefore(now))
                .sorted(Collections.reverseOrder())
                .collect(Collectors.toList());
        view.displayEvents(past, "Eventos que Já Ocorreram");
    }

    private void joinEvent() {
        listUpcomingEvents();
        int eventId = view.promptForInt("Digite o ID do evento que deseja participar: ");

        Optional<Event> eventToJoin = events.stream().filter(e -> e.getId() == eventId).findFirst();

        if (eventToJoin.isPresent()) {
            Event event = eventToJoin.get();
            event.addAttendee(currentUser.getId());
            currentUser.addEventId(event.getId());
            saveEvents();
            view.showMessage("Presença confirmada no evento: " + event.getName());
        } else {
            view.showMessage("Evento com ID " + eventId + " não encontrado.");
        }
    }

    private void viewMyEvents() {
        List<Event> myEvents = events.stream()
                .filter(event -> currentUser.getAttendedEventsIds().contains(event.getId()))
                .sorted()
                .collect(Collectors.toList());

        view.displayEvents(myEvents, "Meus Eventos Confirmados");
    }

    private void cancelParticipation() {
        viewMyEvents();
        if (currentUser.getAttendedEventsIds().isEmpty()){
            return;
        }

        int eventId = view.promptForInt("Digite o ID do evento para cancelar a participação: ");

        Optional<Event> eventToCancel = events.stream().filter(e -> e.getId() == eventId).findFirst();

        if (eventToCancel.isPresent() && currentUser.getAttendedEventsIds().contains((long)eventId)) {
            Event event = eventToCancel.get();
            event.removeAttendee(currentUser.getId());
            currentUser.removeEventId(event.getId());
            saveEvents();
            view.showMessage("Participação no evento '" + event.getName() + "' cancelada.");
        } else {
            view.showMessage("Você não está participando deste evento ou o ID é inválido.");
        }
    }

    private void saveEvents() {
        repository.saveEvents(events);
    }
}