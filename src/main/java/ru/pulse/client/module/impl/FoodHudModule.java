package ru.pulse.client.module.impl;

import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

public final class FoodHudModule extends Module {
    public FoodHudModule() {
        super("Food", "Displays your current hunger level on the HUD.", Category.HUD);
    }
}