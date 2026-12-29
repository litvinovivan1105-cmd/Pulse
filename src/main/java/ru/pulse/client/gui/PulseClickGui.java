package ru.pulse.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import ru.pulse.client.command.AutoCommand;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;
import ru.pulse.client.module.ModuleManager;
import ru.pulse.client.setting.BooleanSetting;
import ru.pulse.client.setting.ModeSetting;
import ru.pulse.client.setting.NumberSetting;
import ru.pulse.client.setting.Setting;

public final class PulseClickGui extends Screen {
    private final ModuleManager modules;
    private final AutoCommand autoCommand;
    private Category selected = Category.VISUALS;
    private Module selectedModule;

    public PulseClickGui(ModuleManager modules, AutoCommand autoCommand) {
        super(Text.literal("Pulse"));
        this.modules = modules;
        this.autoCommand = autoCommand;
    }

    @Override
    protected void init() {
        clearChildren();
        int left = Math.max(12, (width - 520) / 2);
        int top = Math.max(12, (height - 330) / 2);
        int y = top + 42;

        for (Category category : Category.values()) {
            final Category target = category;
            addDrawableChild(ButtonWidget.builder(
                    Text.literal((selected == category ? "> " : "") + category.getTitle()),
                    button -> {
                        selected = target;
                        selectedModule = null;
                        init();
                    }).dimensions(left + 12, y, 112, 20).build());
            y += 24;
        }

        int moduleY = top + 42;
        for (Module module : modules.getModules(selected)) {
            final Module target = module;
            addDrawableChild(ButtonWidget.builder(
                    Text.literal(module.getDisplayName() + (module.isEnabled() ? " [ВКЛ]" : " [ВЫКЛ]")),
                    button -> { target.toggle(); init(); })
                    .dimensions(left + 145, moduleY, 170, 22).build());
            addDrawableChild(ButtonWidget.builder(
                    Text.literal(selectedModule == module ? "Выбрано" : "Настройки"),
                    button -> { selectedModule = target; init(); })
                    .dimensions(left + 320, moduleY, 175, 22).build());
            moduleY += 27;
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Авто-команды / 10 слотов"),
                button -> client.setScreen(new AutoCommandScreen(autoCommand)))
                .dimensions(left + 145, top + 296, 350, 22).build());

        if (selectedModule != null && selectedModule.getCategory() == selected) {
            int settingY = top + 94;
            for (Setting<?> setting : selectedModule.getSettings()) {
                if (setting instanceof BooleanSetting bool) {
                    addDrawableChild(ButtonWidget.builder(
                            Text.literal(setting.getName() + ": " + (bool.getValue() ? "ВКЛ" : "ВЫКЛ")),
                            button -> { bool.toggle(); init(); })
                            .dimensions(left + 325, settingY, 165, 20).build());
                } else if (setting instanceof ModeSetting mode) {
                    addDrawableChild(ButtonWidget.builder(
                            Text.literal(setting.getName() + ": " + mode.getValue()),
                            button -> { mode.cycle(); init(); })
                            .dimensions(left + 325, settingY, 165, 20).build());
                } else if (setting instanceof NumberSetting number) {
                    addDrawableChild(ButtonWidget.builder(
                            Text.literal(setting.getName() + ": " + String.format(java.util.Locale.ROOT, "%.2f", number.getValue()) + " -"),
                            button -> { number.decrease(); init(); })
                            .dimensions(left + 325, settingY, 80, 20).build());
                    addDrawableChild(ButtonWidget.builder(Text.literal("+"),
                            button -> { number.increase(); init(); })
                            .dimensions(left + 410, settingY, 80, 20).build());
                }
                settingY += 25;
            }
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = Math.max(12, (width - 520) / 2);
        int top = Math.max(12, (height - 330) / 2);
        context.fill(left, top, left + 520, top + 330, 0xE8101420);
        context.fill(left, top, left + 520, top + 34, 0xFF202A40);
        context.drawText(textRenderer, "PULSE", left + 14, top + 12, 0xFF65D6FF, false);
        context.drawText(textRenderer, selected.getTitle(), left + 145, top + 22, 0xFFFFFFFF, false);
        if (selectedModule != null) {
            context.drawText(textRenderer, selectedModule.getDisplayName() + " — настройки",
                    left + 325, top + 55, 0xFF65D6FF, false);
            String description = textRenderer.trimToWidth(selectedModule.getDisplayDescription(), 185);
            context.drawText(textRenderer, description, left + 325, top + 73, 0xFFB8C4D8, false);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
