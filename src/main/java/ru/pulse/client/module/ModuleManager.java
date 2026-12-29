package ru.pulse.client.module;

import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void register(Module module) { modules.add(module); }
    public List<Module> getModules() { return Collections.unmodifiableList(modules); }
    public List<Module> getModules(Category category) {
        return modules.stream().filter(module -> module.getCategory() == category).toList();
    }
    public void tick(MinecraftClient client) {
        for (Module module : modules) module.tick(client);
    }
}