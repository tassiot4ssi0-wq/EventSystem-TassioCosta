import model.Event;
import service.EventService;
import service.UserService;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static EventService eventService;
    private static UserService userService;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        eventService = new EventService(scanner);
        userService = new UserService(scanner);

        System.out.println("=".repeat(50));
        System.out.println("🎯 SISTEMA DE EVENTOS DA CIDADE");
        System.out.println("=".repeat(50));

        // Load existing events
        eventService.loadEvents();

        // User registration
        while (!userService.hasUser()) {
            System.out.print("\nDeseja se cadastrar? (S/N): ");
            String option = scanner.nextLine().trim().toUpperCase();
            if (option.equals("S")) {
                userService.registerUser();
            } else if (option.equals("N")) {
                System.out.println("É necessário cadastro para continuar.");
                userService.registerUser();
            }
        }

        // Check for ongoing events
        eventService.displayOngoingNotification();

        // Main menu
        boolean running = true;
        while (running) {
            displayMenu();
            int option = getIntInput();
            running = handleMenuOption(option);
        }

        System.out.println("\n👋 Obrigado por usar o sistema! Até logo!");
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📋 MENU PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("1. 🔍 Listar todos os eventos");
        System.out.println("2. ➕ Cadastrar novo evento");
        System.out.println("3. ✅ Participar de um evento");
        System.out.println("4. 📋 Meus eventos (participação confirmada)");
        System.out.println("5. ❌ Cancelar participação");
        System.out.println("6. ⏰ Eventos mais próximos");
        System.out.println("7. 📅 Eventos que já ocorreram");
        System.out.println("8. 🔴 Eventos acontecendo agora");
        System.out.println("0. 🚪 Sair");
        System.out.println("-".repeat(50));
        System.out.print("Escolha uma opção: ");
    }

    private static boolean handleMenuOption(int option) {
        switch (option) {
            case 1:
                listAllEvents();
                break;
            case 2:
                eventService.addEvent();
                break;
            case 3:
                participateInEvent();
                break;
            case 4:
                showMyEvents();
                break;
            case 5:
                cancelParticipation();
                break;
            case 6:
                showUpcomingEvents();
                break;
            case 7:
                showPastEvents();
                break;
            case 8:
                showOngoingEvents();
                break;
            case 0:
                return false;
            default:
                System.out.println("❌ Opção inválida!");
        }
        return true;
    }

    private static void listAllEvents() {
        List<Event> events = eventService.getAllEvents();
        if (events.isEmpty()) {
            System.out.println("\n📭 Nenhum evento cadastrado.");
        } else {
            System.out.println("\n📅 TODOS OS EVENTOS");
            System.out.println("=".repeat(50));
            for (int i = 0; i < events.size(); i++) {
                System.out.println((i + 1) + ". " + events.get(i));
                System.out.println();
            }
        }
    }

    private static void participateInEvent() {
        List<Event> upcomingEvents = eventService.getUpcomingEvents();
        Event selected = eventService.chooseEvent(upcomingEvents,
                "🎫 SELECIONE UM EVENTO PARA PARTICIPAR:");

        if (selected != null) {
            if (selected.getParticipants().contains(userService.getCurrentUser().getId())) {
                System.out.println("⚠️ Você já está participando deste evento!");
            } else {
                userService.addUserEvent(selected);
                System.out.println("\n✅ Participação confirmada em: " + selected.getName());
            }
        }
    }

    private static void showMyEvents() {
        List<Event> myEvents = userService.getUserEvents();
        if (myEvents.isEmpty()) {
            System.out.println("\n📭 Você ainda não está participando de nenhum evento.");
        } else {
            System.out.println("\n✨ MEUS EVENTOS (Participação Confirmada)");
            System.out.println("=".repeat(50));
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            for (Event event : myEvents) {
                System.out.printf("• %s%n", event.getName());
                System.out.printf("  📍 %s | 🕐 %s%n",
                        event.getAddress(),
                        event.getDateTime().format(formatter));
                System.out.printf("  Status: %s%n", event.getStatus());
                System.out.println();
            }
        }
    }

    private static void cancelParticipation() {
        List<Event> myEvents = userService.getUserEvents();
        Event selected = eventService.chooseEvent(myEvents,
                "❌ SELECIONE UM EVENTO PARA CANCELAR PARTICIPAÇÃO:");

        if (selected != null) {
            userService.removeUserEvent(selected);
            System.out.println("\n✅ Participação cancelada em: " + selected.getName());
        }
    }

    private static void showUpcomingEvents() {
        List<Event> upcoming = eventService.getUpcomingEvents();
        if (upcoming.isEmpty()) {
            System.out.println("\n📭 Nenhum evento futuro programado.");
        } else {
            System.out.println("\n⏰ EVENTOS MAIS PRÓXIMOS");
            System.out.println("=".repeat(50));
            for (Event event : upcoming) {
                System.out.println(event);
                System.out.println();
            }
        }
    }

    private static void showPastEvents() {
        List<Event> past = eventService.getPastEvents();
        if (past.isEmpty()) {
            System.out.println("\n📭 Nenhum evento já ocorrido.");
        } else {
            System.out.println("\n📅 EVENTOS QUE JÁ OCORRERAM");
            System.out.println("=".repeat(50));
            for (Event event : past) {
                System.out.println(event);
                System.out.println();
            }
        }
    }

    private static void showOngoingEvents() {
        List<Event> ongoing = eventService.getOngoingEvents();
        if (ongoing.isEmpty()) {
            System.out.println("\n✅ Nenhum evento está acontecendo no momento.");
        } else {
            System.out.println("\n🔴🔴🔴 EVENTOS ACONTECENDO AGORA! 🔴🔴🔴");
            for (Event event : ongoing) {
                System.out.println(event);
                System.out.println();
            }
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }
}