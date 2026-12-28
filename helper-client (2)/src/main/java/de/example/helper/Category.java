package de.example.helper;

public enum Category {
    COMBAT("Combat"),
    MOVEMENT("Movement"),
    RENDER("Render"),
    PLAYER("Player"),
    LEGAL("Legal"),
    MISC("Misc");

    public final String name;

    Category(String name) {
        this.name = name;
    }
}
