package ru.pulse.client.module.impl;

import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

public final class WatermarkHudModule extends Module {
    public WatermarkHudModule() {
        super("Watermark", "Displays the Pulse client name on the HUD.", Category.HUD);
    }
}