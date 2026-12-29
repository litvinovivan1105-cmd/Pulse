package ru.pulse.client.gui;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import ru.pulse.client.module.ModuleManager;

public final class PulseHud {
    private PulseHud() {}

    public static void register(ModuleManager modules) {
        HudElementRegistry.addLast(Identifier.of("pulse", "hud"), (DrawContext context, net.minecraft.client.render.RenderTickCounter tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;

            int y = 8;
            if (enabled(modules, "FPS")) {
                context.drawTextWithShadow(client.textRenderer, "FPS: " + client.getCurrentFps(), 8, y, 0xFF65D6FF);
                y += 12;
            }
            if (enabled(modules, "Coordinates")) {
                String coords = String.format(java.util.Locale.ROOT, "XYZ: %.1f / %.1f / %.1f",
                        client.player.getX(), client.player.getY(), client.player.getZ());
                context.drawTextWithShadow(client.textRenderer, coords, 8, y, 0xFFFFFFFF);
                y += 12;
            }
            if (enabled(modules, "Direction")) {
                String direction = client.player.getHorizontalFacing().asString().toUpperCase(java.util.Locale.ROOT);
                context.drawTextWithShadow(client.textRenderer, "Facing: " + direction, 8, y, 0xFFB8F28B);
                y += 12;
            }
            if (enabled(modules, "Health")) {
                String health = String.format(java.util.Locale.ROOT, "Health: %.1f", client.player.getHealth());
                context.drawTextWithShadow(client.textRenderer, health, 8, y, 0xFFFF7777);
                y += 12;
            }
            if (enabled(modules, "Food")) {
                context.drawTextWithShadow(client.textRenderer,
                        "Food: " + client.player.getHungerManager().getFoodLevel(), 8, y, 0xFFFFC96B);
                y += 12;
            }
            if (enabled(modules, "Watermark")) {
                context.drawTextWithShadow(client.textRenderer, "Pulse", 8, y, 0xFF65D6FF);
            }
        });
    }

    private static boolean enabled(ModuleManager modules, String name) {
        return modules.getModules().stream()
                .anyMatch(module -> module.getName().equals(name) && module.isEnabled());
    }
}