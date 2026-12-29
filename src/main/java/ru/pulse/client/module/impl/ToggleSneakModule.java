package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

public final class ToggleSneakModule extends Module {
    public ToggleSneakModule() {
        super("Toggle Sneak", "Keeps sneak active while this module is enabled.", Category.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player != null) client.player.setSneaking(true);
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) client.player.setSneaking(false);
    }
}