package ru.pulse.client.module;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.setting.Setting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Module {
    private final String name;
    private final String description;
    private final Category category;
    private final List<Setting<?>> settings = new ArrayList<>();
    private boolean enabled;

    protected Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public final String getName() { return name; }
    public final String getDescription() { return description; }
    public final Category getCategory() { return category; }
    public final boolean isEnabled() { return enabled; }
    public final List<Setting<?>> getSettings() { return Collections.unmodifiableList(settings); }

    protected final <T extends Setting<?>> T addSetting(T setting) {
        settings.add(setting);
        return setting;
    }

    public final void toggle() { setEnabled(!enabled); }
    public final void setEnabled(boolean value) {
        if (enabled == value) return;
        enabled = value;
        if (value) onEnable(); else onDisable();
    }

    public final void tick(MinecraftClient client) {
        if (enabled) onTick(client);
    }

    protected void onEnable() {}
    protected void onDisable() {}
    protected void onTick(MinecraftClient client) {}
}