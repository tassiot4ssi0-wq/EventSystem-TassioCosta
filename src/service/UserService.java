package service;

import model.Event;
import model.User;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class UserService {
    private User currentUser;
    private Scanner scanner;

    public UserService(Scanner scanner) {
        this.scanner = scanner;
    }

    public User registerUser() {
        System.out.println("\n📝 CADASTRO DE USUÁRIO");
        System.out.println("=".repeat(40));

        System.out.print("Nome completo: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Nome não pode ser vazio. Digite novamente: ");
            name = scanner.nextLine().trim();
        }

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        while (!email.contains("@")) {
            System.out.print("Email inválido. Digite novamente: ");
            email = scanner.nextLine().trim();
        }

        System.out.print("Telefone (com DDD): ");
        String phone = scanner.nextLine().trim();

        LocalDate birthDate = null;
        while (birthDate == null) {
            System.out.print("Data de nascimento (DD/MM/AAAA): ");
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                birthDate = LocalDate.parse(scanner.nextLine().trim(), formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida! Use o formato DD/MM/AAAA");
            }
        }

        currentUser = new User(name, email, phone, birthDate);
        System.out.println("\n✅ Usuário cadastrado com sucesso!");
        System.out.println(currentUser);
        return currentUser;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public List<Event> getUserEvents() {
        return currentUser != null ? currentUser.getRegisteredEvents() : List.of();
    }

    public void addUserEvent(Event event) {
        if (currentUser != null) {
            currentUser.addEvent(event);
        }
    }

    public void removeUserEvent(Event event) {
        if (currentUser != null) {
            currentUser.removeEvent(event);
        }
    }

    public boolean hasUser() {
        return currentUser != null;
    }
}