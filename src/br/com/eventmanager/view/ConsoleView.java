package br.com.eventmanager.view;

import br.com.eventmanager.model.Category;
import br.com.eventmanager.model.Event;
import br.com.eventmanager.model.User;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public int displayMainMenu() {
        System.out.println("\n--- BEM-VINDO AO SISTEMA DE EVENTOS ---");
        System.out.println("1. Fazer Login (com E-mail)");
        System.out.println("2. Criar Novo Usuário");
        System.out.println("0. Sair");
        return promptForInt("Escolha uma opção: ");
    }

    public User getNewUserDetails() {
        System.out.println("\n--- CADASTRO DE NOVO USUÁRIO ---");
        String name = promptForString("Nome completo: ");
        String email = promptForString("E-mail: ");
        String city = promptForString("Sua cidade: ");
        return new User(name, email, city);
    }

    public String getLoginEmail() {
        return promptForString("Digite seu e-mail para login: ");
    }

    public int displayEventsMenu(String userName) {
        System.out.println("\n--- MENU DE EVENTOS --- (Logado como: " + userName + ")");
        System.out.println("1. Listar TODOS os próximos eventos");
        System.out.println("2. Listar eventos que estão acontecendo AGORA");
        System.out.println("3. Listar eventos que já ocorreram");
        System.out.println("4. Criar um novo evento");
        System.out.println("5. Participar de um evento");
        System.out.println("6. Ver meus eventos confirmados");
        System.out.println("7. Cancelar participação em um evento");
        System.out.println("0. Deslogar e Voltar ao Menu Principal");
        return promptForInt("Escolha uma opção: ");
    }

    public Event getNewEventDetails() {
        System.out.println("\n--- CADASTRO DE NOVO EVENTO ---");
        String name = promptForString("Nome do evento: ");
        String address = promptForString("Endereço (Rua, Nº, Bairro): ");
        Category category = promptForCategory();
        LocalDateTime dateTime = promptForDateTime();
        String description = promptForString("Descrição do evento: ");

        return new Event(name, address, category, dateTime, description);
    }

    public void displayEvents(List<Event> events, String title) {
        System.out.println("\n--- " + title.toUpperCase() + " ---");
        if (events.isEmpty()) {
            System.out.println("Nenhum evento encontrado.");
        } else {
            for (Event event : events) {
                System.out.println("------------------------------------");
                System.out.println(event);
            }
            System.out.println("------------------------------------");
        }
    }

    private Category promptForCategory() {
        System.out.println("Categorias disponíveis:");
        for (Category cat : Category.values()) {
            System.out.printf("%d. %s\n", cat.ordinal() + 1, cat.getDescription());
        }
        while (true) {
            int choice = promptForInt("Escolha a categoria pelo número: ");
            if (choice > 0 && choice <= Category.values().length) {
                return Category.values()[choice - 1];
            }
            showMessage("Opção de categoria inválida. Tente novamente.");
        }
    }

    private LocalDateTime promptForDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        while (true) {
            String dateTimeString = promptForString("Data e Hora do evento (formato dd/MM/yyyy HH:mm): ");
            try {
                return LocalDateTime.parse(dateTimeString, formatter);
            } catch (DateTimeParseException e) {
                showMessage("Formato de data/hora inválido. Use o formato dd/MM/yyyy HH:mm. Tente novamente.");
            }
        }
    }

    public int promptForInt(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada inválida. Por favor, digite um número: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    public String promptForString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }
}