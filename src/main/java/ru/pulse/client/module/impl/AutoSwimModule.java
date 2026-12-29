package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

/** Automatically swims upward while the player is in water. */
public final class AutoSwimModule extends Module {
    public AutoSwimModule() {
        super("Auto Swim", "Holds jump while touching water.", Category.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player != null && client.currentScreen == null && client.player.isTouchingWater()) {
            client.options.jumpKey.setPressed(true);
        } else {
            client.options.jumpKey.setPressed(false);
        }
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) client.options.jumpKey.setPressed(false);
    }
}
