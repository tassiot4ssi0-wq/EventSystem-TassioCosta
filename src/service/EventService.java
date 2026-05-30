package service;

import model.Event;
import model.EventCategory;
import repository.EventRepository;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class EventService {
    private EventRepository repository;
    private Scanner scanner;

    public EventService(Scanner scanner) {
        this.repository = new EventRepository();
        this.scanner = scanner;
    }

    public void loadEvents() {
        repository.loadFromFile();
    }

    public void addEvent() {
        System.out.println("\n📅 CADASTRO DE EVENTO");
        System.out.println("=".repeat(40));

        System.out.print("Nome do evento: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Nome não pode ser vazio: ");
            name = scanner.nextLine().trim();
        }

        System.out.print("Endereço: ");
        String address = scanner.nextLine().trim();

        EventCategory.displayCategories();
        int categoryChoice = 0;
        while (categoryChoice < 1 || categoryChoice > EventCategory.values().length) {
            System.out.print("Escolha a categoria (1-" + EventCategory.values().length + "): ");
            try {
                categoryChoice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida!");
            }
        }
        EventCategory category = EventCategory.values()[categoryChoice - 1];

        LocalDateTime dateTime = null;
        while (dateTime == null) {
            System.out.print("Data e hora (DD/MM/AAAA HH:MM): ");
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                dateTime = LocalDateTime.parse(scanner.nextLine().trim(), formatter);
                if (dateTime.isBefore(LocalDateTime.now())) {
                    System.out.println("⚠️ Evento no passado! Você pode cadastrar, mas será listado como já ocorrido.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido! Use: DD/MM/AAAA HH:MM");
            }
        }

        System.out.print("Descrição do evento: ");
        String description = scanner.nextLine().trim();

        Event event = new Event(name, address, category, dateTime, description);
        repository.addEvent(event);

        System.out.println("\n✅ Evento cadastrado com sucesso!");
        System.out.println(event);
    }

    public List<Event> getAllEvents() {
        return repository.getAllEvents();
    }

    public List<Event> getUpcomingEvents() {
        return repository.getAllEvents().stream()
                .filter(e -> !e.isPast())
                .sorted((e1, e2) -> e1.getDateTime().compareTo(e2.getDateTime()))
                .collect(Collectors.toList());
    }

    public List<Event> getPastEvents() {
        return repository.getAllEvents().stream()
                .filter(Event::isPast)
                .sorted((e1, e2) -> e2.getDateTime().compareTo(e1.getDateTime()))
                .collect(Collectors.toList());
    }

    public List<Event> getEventsSortedByDateTime() {
        return repository.getAllEvents().stream()
                .sorted((e1, e2) -> e1.getDateTime().compareTo(e2.getDateTime()))
                .collect(Collectors.toList());
    }

    public List<Event> getOngoingEvents() {
        return repository.getAllEvents().stream()
                .filter(Event::isOngoing)
                .collect(Collectors.toList());
    }

    public void displayOngoingNotification() {
        List<Event> ongoing = getOngoingEvents();
        if (!ongoing.isEmpty()) {
            System.out.println("\n🔴🔴🔴 EVENTOS ACONTECENDO AGORA! 🔴🔴🔴");
            for (Event event : ongoing) {
                System.out.println(event);
                System.out.println("-".repeat(50));
            }
        }
    }

    public Event chooseEvent(List<Event> events, String actionMessage) {
        if (events.isEmpty()) {
            System.out.println("Nenhum evento disponível.");
            return null;
        }

        System.out.println("\n" + actionMessage);
        for (int i = 0; i < events.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, events.get(i).getName());
            System.out.printf("   📍 %s | 🕐 %s%n",
                    events.get(i).getAddress(),
                    events.get(i).getDateTime().format(DateTimeFormatter.ofPattern("dd/MM HH:mm")));
        }

        int choice = 0;
        while (choice < 1 || choice > events.size()) {
            System.out.print("Escolha o evento (0 para cancelar): ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 0) return null;
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida!");
            }
        }
        return events.get(choice - 1);
    }
}