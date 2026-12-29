package ru.pulse.client.module;

public enum Category {
    COMBAT("Combat"), VISUALS("Visuals"), MOVEMENT("Movement"),
    PLAYER("Player"), HUD("HUD"), WORLD("World"), MISC("Misc"), OPTIMIZATION("Optimization");

    private final String title;
    Category(String title) { this.title = title; }
    public String getTitle() { return switch (this) { case COMBAT -> "Бой"; case VISUALS -> "Визуальные эффекты"; case MOVEMENT -> "Передвижение"; case PLAYER -> "Игрок"; case HUD -> "Интерфейс"; case WORLD -> "Мир"; case MISC -> "Разное"; case OPTIMIZATION -> "Оптимизация"; }; }
}
