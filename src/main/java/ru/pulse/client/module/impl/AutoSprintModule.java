package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;
import ru.pulse.client.setting.BooleanSetting;

public final class AutoSprintModule extends Module {
    private final BooleanSetting onlyForward = addSetting(new BooleanSetting(
            "Only forward", "Sprint only while moving forward.", true));

    public AutoSprintModule() {
        super("Auto Sprint", "Automatically sprint while moving.", Category.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null) return;
        boolean moving = client.options.forwardKey.isPressed();
        if (moving && !client.player.isSneaking()) client.player.setSprinting(true);
    }
}