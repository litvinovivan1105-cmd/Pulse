package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

/** Requests respawn as soon as the local player is dead. */
public final class AutoRespawnModule extends Module {
    public AutoRespawnModule() {
        super("Auto Respawn", "Automatically respawns after death.", Category.PLAYER);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player != null && client.player.isDead()) {
            client.player.requestRespawn();
        }
    }
}
