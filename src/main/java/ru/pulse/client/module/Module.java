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
    public final String getDisplayName() {
        return switch (name) {
            case "Auto Sprint" -> "Авто-бег";
            case "Auto Jump" -> "Авто-прыжок";
            case "Toggle Sneak" -> "Переключатель приседания";
            case "Auto Walk" -> "Авто-ходьба";
            case "Auto Swim" -> "Авто-плавание";
            case "Auto Respawn" -> "Авто-возрождение";
            case "Coordinates" -> "Координаты";
            case "FPS" -> "Счётчик FPS";
            case "Direction" -> "Направление";
            case "Health" -> "Здоровье";
            case "Food" -> "Голод";
            case "Watermark" -> "Логотип Pulse";
            case "KillEffect" -> "Эффект убийства";
            case "Fullbright" -> "Полная яркость";
            case "NoViewBob" -> "Без покачивания камеры";
            case "AutoTool" -> "Авто-инструмент";
            default -> name;
        };
    }
    public final String getDescription() { return description; }
    public final String getDisplayDescription() {
        return switch (name) {
            case "Auto Sprint" -> "Автоматически включает бег.";
            case "Auto Jump" -> "Автоматически прыгает при движении.";
            case "Toggle Sneak" -> "Включает приседание переключателем.";
            case "Auto Walk" -> "Автоматически удерживает движение вперёд.";
            case "Auto Swim" -> "Помогает автоматически плыть.";
            case "Auto Respawn" -> "Автоматически возрождает после смерти.";
            case "Coordinates" -> "Показывает координаты игрока на экране.";
            case "FPS" -> "Показывает текущую частоту кадров.";
            case "Direction" -> "Показывает направление взгляда.";
            case "Health" -> "Показывает уровень здоровья.";
            case "Food" -> "Показывает уровень сытости.";
            case "Watermark" -> "Показывает название клиента Pulse.";
            case "KillEffect" -> "Показывает эффект частиц при смерти другого игрока.";
            case "Fullbright" -> "Повышает яркость мира.";
            case "NoViewBob" -> "Отключает покачивание камеры при движении.";
            case "AutoTool" -> "Выбирает подходящий инструмент для блока под прицелом.";
            default -> description;
        };
    }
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