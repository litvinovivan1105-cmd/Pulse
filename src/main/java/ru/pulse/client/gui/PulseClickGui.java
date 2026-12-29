package ru.pulse.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;
import ru.pulse.client.module.ModuleManager;

public final class PulseClickGui extends Screen {
    private final ModuleManager modules;
    private Category selected = Category.VISUALS;

    public PulseClickGui(ModuleManager modules) {
        super(Text.literal("Pulse"));
        this.modules = modules;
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
                    button -> { selected = target; init(); })
                    .dimensions(left + 12, y, 112, 20).build());
            y += 24;
        }

        int moduleY = top + 42;
        for (Module module : modules.getModules(selected)) {
            addDrawableChild(ButtonWidget.builder(
                    Text.literal(module.getName() + (module.isEnabled() ? "  [ON]" : "  [OFF]")),
                    button -> { module.toggle(); init(); })
                    .dimensions(left + 145, moduleY, 350, 22).build());
            moduleY += 27;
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
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
