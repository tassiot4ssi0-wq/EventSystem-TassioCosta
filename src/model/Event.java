package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Event {
    private String id;
    private String name;
    private String address;
    private EventCategory category;
    private LocalDateTime dateTime;
    private String description;
    private List<String> participants;

    public Event(String name, String address, EventCategory category, LocalDateTime dateTime, String description) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.address = address;
        this.category = category;
        this.dateTime = dateTime;
        this.description = description;
        this.participants = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public EventCategory getCategory() { return category; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getDescription() { return description; }
    public List<String> getParticipants() { return new ArrayList<>(participants); }

    public void addParticipant(String userId) {
        if (!participants.contains(userId)) {
            participants.add(userId);
        }
    }

    public void removeParticipant(String userId) {
        participants.remove(userId);
    }

    public boolean isPast() {
        return dateTime.isBefore(LocalDateTime.now());
    }

    public boolean isOngoing() {
        LocalDateTime now = LocalDateTime.now();
        return dateTime.isBefore(now) && dateTime.plusHours(3).isAfter(now);
    }

    public String getStatus() {
        if (isOngoing()) return "ACONTECENDO AGORA!";
        if (isPast()) return "Já ocorreu";
        return "Programado";
    }

    public String toFileString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return id + "|" + name + "|" + address + "|" + category.name() + "|" + dateTime.format(formatter) + "|" + description;
    }

    public static Event fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 6) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            return new Event(parts[1], parts[2], EventCategory.valueOf(parts[3]), LocalDateTime.parse(parts[4], formatter), parts[5]);
        }
        return null;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "[" + category.getDisplayName() + "] " + name + " - " + getStatus() +
                "\n   Local: " + address + " | Horário: " + dateTime.format(formatter) +
                "\n   Descrição: " + description;
    }
}