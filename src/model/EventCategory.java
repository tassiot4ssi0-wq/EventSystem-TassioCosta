package model;

public enum EventCategory {
    PARTY("🎉 Festa"),
    SPORTS("⚽ Evento Esportivo"),
    SHOW("🎤 Show"),
    CONFERENCE("📚 Conferência"),
    WORKSHOP("🔧 Workshop"),
    OTHER("📌 Outro");

    private String displayName;

    EventCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static void displayCategories() {
        System.out.println("\nCategorias disponíveis:");
        System.out.println("1 - 🎉 Festa");
        System.out.println("2 - ⚽ Evento Esportivo");
        System.out.println("3 - 🎤 Show");
        System.out.println("4 - 📚 Conferência");
        System.out.println("5 - 🔧 Workshop");
        System.out.println("6 - 📌 Outro");
    }
}
