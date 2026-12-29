package ru.pulse.client.setting;

public abstract class Setting<T> {
    private final String name;
    private final String description;
    private T value;

    protected Setting(String name, String description, T defaultValue) {
        this.name = name;
        this.description = description;
        this.value = validate(defaultValue);
    }

    public final String getName() { return name; }
    public final String getDescription() { return description; }
    public final T getValue() { return value; }
    public final void setValue(T value) { this.value = validate(value); }
    protected T validate(T value) { return value; }
}
