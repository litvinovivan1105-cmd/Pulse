package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;
import ru.pulse.client.setting.BooleanSetting;

public final class AutoJumpModule extends Module {
    private final BooleanSetting forwardOnly = addSetting(new BooleanSetting(
            "Forward only", "Jump only while the forward key is held.", true));

    public AutoJumpModule() {
        super("Auto Jump", "Automatically jump while walking.", Category.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null || !client.player.isOnGround()) return;
        boolean movingForward = client.options.forwardKey.isPressed();
        if ((!forwardOnly.getValue() || movingForward)
                && !client.player.isSneaking()
                && !client.player.isTouchingWater()) {
            client.player.jump();
        }
    }
}