package ru.pulse.client.module.impl;

import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

public final class FpsHudModule extends Module {
    public FpsHudModule() {
        super("FPS", "Displays the current frames per second.", Category.HUD);
    }
}