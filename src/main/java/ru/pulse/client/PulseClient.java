package ru.pulse.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import ru.pulse.client.command.AutoCommand;
import ru.pulse.client.gui.PulseClickGui;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.ModuleManager;
import ru.pulse.client.module.impl.ExampleToggleModule;

public final class PulseClient implements ClientModInitializer {
    public static final String NAME = "Pulse";
    public static final String VERSION = "0.2.0";
    private final AutoCommand autoCommand = new AutoCommand();
    private final ModuleManager moduleManager = new ModuleManager();
    private boolean guiKeyWasDown;

    @Override
    public void onInitializeClient() {
        autoCommand.load();
        registerInitialModules();
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
    }

    private void registerInitialModules() {
        // These entries validate the category/module UI. Real gameplay features
        // will be added individually rather than exposing non-working toggles.
        moduleManager.register(new ExampleToggleModule(
                "Module API example", "Demonstrates the module toggle lifecycle.", Category.MISC));
    }

    private void onTick(MinecraftClient client) {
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
