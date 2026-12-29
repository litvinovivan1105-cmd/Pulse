package ru.pulse.client.setting;

import java.util.List;

public final class ModeSetting extends Setting<String> {
    private final List<String> modes;
    public ModeSetting(String name, String description, String defaultMode, List<String> modes) {
        super(name, description, defaultMode);
        if (modes == null || modes.isEmpty()) throw new IllegalArgumentException("Modes cannot be empty");
        this.modes = List.copyOf(modes);
        setValue(defaultMode);
    }
    public List<String> getModes() { return modes; }
    @Override protected String validate(String value) {
        return modes.contains(value) ? value : modes.get(0);
    }
    public void cycle() {
        int index = modes.indexOf(getValue());
        setValue(modes.get((index + 1) % modes.size()));
    }
}
