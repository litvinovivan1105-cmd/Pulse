package ru.pulse.client.module.impl;

import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

public final class HealthHudModule extends Module {
    public HealthHudModule() {
        super("Health", "Displays your current health on the HUD.", Category.HUD);
    }
}