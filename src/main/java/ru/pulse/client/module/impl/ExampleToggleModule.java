package ru.pulse.client.module.impl;

import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;
import ru.pulse.client.setting.BooleanSetting;
import ru.pulse.client.setting.ModeSetting;
import ru.pulse.client.setting.NumberSetting;
import java.util.List;

/**
 * Demonstration module for testing the settings UI.
 * It intentionally does not change gameplay.
 */
public final class ExampleToggleModule extends Module {
    public final BooleanSetting exampleSwitch;
    public final NumberSetting exampleAmount;
    public final ModeSetting exampleMode;

    public ExampleToggleModule(String name, String description, Category category) {
        super(name, description, category);
        exampleSwitch = addSetting(new BooleanSetting("Example switch", "Demo boolean option", true));
        exampleAmount = addSetting(new NumberSetting("Example value", "Demo numeric option", 5.0, 0.0, 10.0, 0.5));
        exampleMode = addSetting(new ModeSetting("Example mode", "Demo mode selector", "Normal",
                List.of("Normal", "Fast", "Quiet")));
    }
}
