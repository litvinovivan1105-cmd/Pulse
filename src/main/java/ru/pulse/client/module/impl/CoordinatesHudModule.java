package ru.pulse.client.module.impl;

import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

public final class CoordinatesHudModule extends Module {
    public CoordinatesHudModule() {
        super("Coordinates", "Shows your current XYZ position on the HUD.", Category.HUD);
    }
}