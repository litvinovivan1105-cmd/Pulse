package ru.pulse.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import ru.pulse.client.command.AutoCommand;

public final class PulseClient implements ClientModInitializer {
    public static final String NAME = "Pulse";
    public static final String VERSION = "0.1.0";
    private final AutoCommand autoCommand = new AutoCommand();

    @Override
    public void onInitializeClient() {
        autoCommand.load();
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
    }

    private void onTick(MinecraftClient client) {
        if (client.player == null || client.getWindow() == null) return;
        autoCommand.tick(client, GLFW.glfwGetKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_UNKNOWN));
    }
}
