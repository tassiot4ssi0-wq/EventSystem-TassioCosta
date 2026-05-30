package repository;

import model.Event;
import model.EventCategory;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EventRepository {
    private List<Event> events;
    private static final String FILE_NAME = "events.data";

    public EventRepository() {
        events = new ArrayList<>();
        loadFromFile();
    }

    public List<Event> getAllEvents() {
        return new ArrayList<>(events);
    }

    public void addEvent(Event event) {
        events.add(event);
        saveToFile();
    }

    public void loadFromFile() {  // TORNEI PÚBLICO
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            createSampleEvents();
            return;
        }

        events.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Event event = Event.fromFileString(line);
                if (event != null) {
                    events.add(event);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar: " + e.getMessage());
        }

        if (events.isEmpty()) {
            createSampleEvents();
        }
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Event event : events) {
                writer.write(event.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    private void createSampleEvents() {
        LocalDateTime now = LocalDateTime.now();

        events.add(new Event("Festa Junina", "Parque da Cidade", EventCategory.PARTY,
                now.plusDays(5).withHour(19).withMinute(0),
                "Festa tradicional com comidas típicas"));

        events.add(new Event("Final do Campeonato", "Estádio Municipal", EventCategory.SPORTS,
                now.plusDays(2).withHour(16).withMinute(0),
                "Grande final do campeonato local"));

        events.add(new Event("Show Nacional", "Centro de Eventos", EventCategory.SHOW,
                now.plusHours(1),
                "Apresentação da banda principal"));

        saveToFile();
    }
}