package ru.pulse.client.command;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Ten configurable command slots. A slot sends its command once when its
 * assigned keyboard key is pressed. Commands are sent as normal chat commands.
 */
public final class AutoCommand {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path file = MinecraftClient.getInstance().runDirectory.toPath()
            .resolve("config").resolve("pulse-autocommand.json");
    private Config config = new Config();
    private final boolean[] wasDown = new boolean[10];

    public void load() {
        try {
            Files.createDirectories(file.getParent());
            if (Files.exists(file)) {
                Config loaded = GSON.fromJson(Files.readString(file), Config.class);
                if (loaded != null && loaded.slots != null) config = loaded;
            } else save();
            normalize();
        } catch (Exception exception) {
            config = new Config();
        }
    }

    public void save() {
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, GSON.toJson(config));
        } catch (IOException exception) {
            System.err.println("[Pulse] Could not save AutoCommand: " + exception.getMessage());
        }
    }

    public void tick(MinecraftClient client, int ignored) {
        if (client.player == null || client.currentScreen != null) {
            for (int i = 0; i < wasDown.length; i++) wasDown[i] = false;
            return;
        }
        long window = client.getWindow().getHandle();
        for (int i = 0; i < config.slots.size(); i++) {
            Slot slot = config.slots.get(i);
            boolean down = slot.enabled && slot.keyCode > 0
                    && GLFW.glfwGetKey(window, slot.keyCode) == GLFW.GLFW_PRESS;
            if (down && !wasDown[i] && !slot.command.isBlank()) {
                String command = slot.command.trim();
                if (command.startsWith("/")) command = command.substring(1);
                client.player.networkHandler.sendChatCommand(command);
            }
            wasDown[i] = down;
        }
    }

    public List<Slot> getSlots() { return List.copyOf(config.slots); }

    public void setSlot(int index, String command, int keyCode, boolean enabled) {
        if (index < 0 || index >= 10) throw new IndexOutOfBoundsException(index);
        Slot slot = config.slots.get(index);
        slot.command = command == null ? "" : command;
        slot.keyCode = Math.max(0, keyCode);
        slot.enabled = enabled;
        save();
    }

    private void normalize() {
        while (config.slots.size() < 10) config.slots.add(new Slot());
        while (config.slots.size() > 10) config.slots.remove(config.slots.size() - 1);
    }

    public static final class Slot {
        public String command = "";
        public int keyCode = GLFW.GLFW_KEY_UNKNOWN;
        public boolean enabled = false;
    }

    private static final class Config {
        private List<Slot> slots = new ArrayList<>(10);
        private Config() { for (int i = 0; i < 10; i++) slots.add(new Slot()); }
    }
}
