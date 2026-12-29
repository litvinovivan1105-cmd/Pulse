package ru.pulse.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import ru.pulse.client.command.AutoCommand;

import java.util.ArrayList;
import java.util.List;

public final class AutoCommandScreen extends Screen {
    private final AutoCommand autoCommand;
    private final List<TextFieldWidget> commandFields = new ArrayList<>();
    private boolean waitingForKey;
    private int waitingSlot = -1;

    public AutoCommandScreen(AutoCommand autoCommand) {
        super(Text.literal("Pulse - AutoCommand"));
        this.autoCommand = autoCommand;
    }

    @Override
    protected void init() {
        clearChildren();
        commandFields.clear();
        int left = Math.max(8, (width - 520) / 2);
        int top = Math.max(8, (height - 330) / 2);

        addDrawableChild(ButtonWidget.builder(Text.literal("Back"),
                button -> close()).dimensions(left + 8, top + 8, 70, 20).build());

        if (commandFields.size() != 10) return;
        List<AutoCommand.Slot> slots = autoCommand.getSlots();
        for (int i = 0; i < 10; i++) {
            final int index = i;
            AutoCommand.Slot slot = slots.get(i);
            int y = top + 38 + i * 25;

            TextFieldWidget field = new TextFieldWidget(textRenderer,
                    left + 8, y, 275, 20, Text.literal("Command " + (i + 1)));
            field.setMaxLength(256);
            field.setText(slot.command == null ? "" : slot.command);
            commandFields.add(field);
            addDrawableChild(field);

            addDrawableChild(ButtonWidget.builder(
                    Text.literal(waitingForKey && waitingSlot == i
                            ? "Press key..." : keyLabel(slot.keyCode)),
                    button -> {
                        saveFields();
                        waitingForKey = true;
                        waitingSlot = index;
                        init();
                    }).dimensions(left + 290, y, 115, 20).build());

            addDrawableChild(ButtonWidget.builder(
                    Text.literal(slot.enabled ? "ON" : "OFF"),
                    button -> {
                        saveFields();
                        AutoCommand.Slot current = autoCommand.getSlots().get(index);
                        autoCommand.setSlot(index, current.command, current.keyCode, !current.enabled);
                        init();
                    }).dimensions(left + 410, y, 55, 20).build());
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Save"),
                button -> { saveFields(); close(); })
                .dimensions(left + 410, top + 8, 75, 20).build());
    }

    private void saveFields() {
        if (commandFields.size() != 10) return;
        List<AutoCommand.Slot> slots = autoCommand.getSlots();
        for (int i = 0; i < 10; i++) {
            AutoCommand.Slot slot = slots.get(i);
            autoCommand.setSlot(i, commandFields.get(i).getText(), slot.keyCode, slot.enabled);
        }
    }

    private static String keyLabel(int keyCode) {
        if (keyCode <= 0) return "Unbound";
        String name = GLFW.glfwGetKeyName(keyCode, 0);
        return name == null ? "Key " + keyCode : name.toUpperCase(java.util.Locale.ROOT);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (waitingForKey && waitingSlot >= 0) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                saveFields();
                waitingForKey = false;
                waitingSlot = -1;
                init();
                return true;
            }
            saveFields();
            AutoCommand.Slot slot = autoCommand.getSlots().get(waitingSlot);
            autoCommand.setSlot(waitingSlot, slot.command, keyCode, slot.enabled);
            waitingForKey = false;
            waitingSlot = -1;
            init();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = Math.max(8, (width - 520) / 2);
        int top = Math.max(8, (height - 330) / 2);
        context.fill(left, top, left + 520, top + 330, 0xE8101420);
        context.fill(left, top, left + 520, top + 32, 0xFF202A40);
        context.drawText(textRenderer, "PULSE  /  AUTO COMMAND", left + 90, top + 14, 0xFF65D6FF, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        saveFields();
        super.close();
    }

    @Override
    public boolean shouldPause() { return false; }
}
