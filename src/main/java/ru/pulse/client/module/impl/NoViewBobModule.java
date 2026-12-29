package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

/** Disables first-person camera bobbing while preserving the user's preference. */
public final class NoViewBobModule extends Module {
    private Boolean previousValue;

    public NoViewBobModule() {
        super("NoViewBob", "Removes camera bobbing while moving.", Category.VISUALS);
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) {
            previousValue = client.options.getBobView().getValue();
            client.options.getBobView().setValue(false);
        }
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client != null) client.options.getBobView().setValue(false);
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && previousValue != null) {
            client.options.getBobView().setValue(previousValue);
            previousValue = null;
        }
    }
}
