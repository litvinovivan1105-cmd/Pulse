package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

/** Holds the forward key while enabled. */
public final class AutoWalkModule extends Module {
    public AutoWalkModule() {
        super("Auto Walk", "Automatically holds the forward movement key.", Category.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player != null && client.currentScreen == null) {
            client.options.forwardKey.setPressed(true);
        }
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) client.options.forwardKey.setPressed(false);
    }
}
