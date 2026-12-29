package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;
import ru.pulse.client.setting.NumberSetting;

/** Client-side brightness boost that restores the user's gamma when disabled. */
public final class FullbrightModule extends Module {
    private final NumberSetting gamma = addSetting(new NumberSetting(
            "Gamma", "Brightness level.", 16.0, 1.0, 16.0, 1.0));
    private Double previousGamma;

    public FullbrightModule() {
        super("Fullbright", "Brightens dark areas by increasing client gamma.", Category.VISUALS);
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) {
            previousGamma = client.options.getGamma().getValue();
            apply(client);
        }
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client != null) apply(client);
    }

    private void apply(MinecraftClient client) {
        client.options.getGamma().setValue(gamma.getValue());
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && previousGamma != null) {
            client.options.getGamma().setValue(previousGamma);
            previousGamma = null;
        }
    }
}
