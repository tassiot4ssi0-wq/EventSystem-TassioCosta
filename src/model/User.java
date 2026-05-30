package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
    private String id;
    private String name;
    private String email;
    private String phone;
    private LocalDate birthDate;
    private List<Event> registeredEvents;

    public User(String name, String email, String phone, LocalDate birthDate) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.birthDate = birthDate;
        this.registeredEvents = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Event> getRegisteredEvents() { return new ArrayList<>(registeredEvents); }

    public void addEvent(Event event) {
        if (!registeredEvents.contains(event)) {
            registeredEvents.add(event);
            event.addParticipant(this.id);
        }
    }

    public void removeEvent(Event event) {
        registeredEvents.remove(event);
        event.removeParticipant(this.id);
    }

    @Override
    public String toString() {
        return "Usuário: " + name + " | Email: " + email + " | Telefone: " + phone;
    }
}