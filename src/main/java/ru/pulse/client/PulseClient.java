package ru.pulse.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import ru.pulse.client.command.AutoCommand;
import ru.pulse.client.gui.PulseClickGui;
import ru.pulse.client.gui.PulseHud;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.ModuleManager;
import ru.pulse.client.module.impl.AutoJumpModule;
import ru.pulse.client.module.impl.AutoSprintModule;
import ru.pulse.client.module.impl.AutoWalkModule;
import ru.pulse.client.module.impl.AutoSwimModule;
import ru.pulse.client.module.impl.AutoToolModule;
import ru.pulse.client.module.impl.AutoRespawnModule;
import ru.pulse.client.module.impl.CoordinatesHudModule;
import ru.pulse.client.module.impl.FpsHudModule;
import ru.pulse.client.module.impl.FoodHudModule;
import ru.pulse.client.module.impl.DirectionHudModule;
import ru.pulse.client.module.impl.HealthHudModule;
import ru.pulse.client.module.impl.KillEffectModule;
import ru.pulse.client.module.impl.FullbrightModule;
import ru.pulse.client.module.impl.NoViewBobModule;
import ru.pulse.client.module.impl.ToggleSneakModule;
import ru.pulse.client.module.impl.WatermarkHudModule;

public final class PulseClient implements ClientModInitializer {
    public static final String NAME = "Pulse";
    public static final String VERSION = "0.3.0";
    private final AutoCommand autoCommand = new AutoCommand();
    private final ModuleManager moduleManager = new ModuleManager();
    private boolean guiKeyWasDown;

    @Override
    public void onInitializeClient() {
        autoCommand.load();
        registerInitialModules();
        PulseHud.register(moduleManager);
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
    }

    private void registerInitialModules() {
        moduleManager.register(new AutoSprintModule());
        moduleManager.register(new AutoJumpModule());
        moduleManager.register(new ToggleSneakModule());
        moduleManager.register(new AutoWalkModule());
        moduleManager.register(new AutoSwimModule());
        moduleManager.register(new AutoToolModule());
        moduleManager.register(new AutoRespawnModule());
        moduleManager.register(new CoordinatesHudModule());
        moduleManager.register(new FpsHudModule());
        moduleManager.register(new DirectionHudModule());
        moduleManager.register(new HealthHudModule());
        moduleManager.register(new FoodHudModule());
        moduleManager.register(new WatermarkHudModule());
        moduleManager.register(new KillEffectModule());
        moduleManager.register(new FullbrightModule());
        moduleManager.register(new NoViewBobModule());
    }

    private void onTick(MinecraftClient client) {
        moduleManager.tick(client);
        if (client.player == null || client.getWindow() == null) return;
        autoCommand.tick(client, 0);

        boolean guiDown = GLFW.glfwGetKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_RIGHT_SHIFT)
                == GLFW.GLFW_PRESS;
        if (guiDown && !guiKeyWasDown && client.currentScreen == null) {
            client.setScreen(new PulseClickGui(moduleManager, autoCommand));
        }
        guiKeyWasDown = guiDown;
    }
}