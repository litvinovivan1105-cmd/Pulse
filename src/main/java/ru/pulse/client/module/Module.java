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
            case "AutoSprint" -> "Авто-бег";
            case "AutoJump" -> "Авто-прыжок";
            case "ToggleSneak" -> "Переключатель приседания";
            case "AutoWalk" -> "Авто-ходьба";
            case "AutoSwim" -> "Авто-плавание";
            case "AutoRespawn" -> "Авто-возрождение";
            case "CoordinatesHUD" -> "Координаты";
            case "FPSHUD" -> "Счётчик FPS";
            case "DirectionHUD" -> "Направление";
            case "HealthHUD" -> "Здоровье";
            case "FoodHUD" -> "Голод";
            case "WatermarkHUD" -> "Логотип Pulse";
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
            case "AutoSprint" -> "Автоматически включает бег.";
            case "AutoJump" -> "Автоматически прыгает при движении.";
            case "ToggleSneak" -> "Включает приседание переключателем.";
            case "AutoWalk" -> "Автоматически удерживает движение вперёд.";
            case "AutoSwim" -> "Помогает автоматически плыть.";
            case "AutoRespawn" -> "Автоматически возрождает после смерти.";
            case "CoordinatesHUD" -> "Показывает координаты игрока на экране.";
            case "FPSHUD" -> "Показывает текущую частоту кадров.";
            case "DirectionHUD" -> "Показывает направление взгляда.";
            case "HealthHUD" -> "Показывает уровень здоровья.";
            case "FoodHUD" -> "Показывает уровень сытости.";
            case "WatermarkHUD" -> "Показывает название клиента Pulse.";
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