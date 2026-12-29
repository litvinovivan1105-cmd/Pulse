package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/** Spawns a short client-side particle burst when another player dies nearby. */
public final class KillEffectModule extends Module {
    private final Set<UUID> handledDeaths = new HashSet<>();

    public KillEffectModule() {
        super("KillEffect", "Shows a totem-style particle burst when another player dies.", Category.VISUALS);
    }

    @Override
    protected void onEnable() {
        handledDeaths.clear();
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.world == null || client.player == null) return;

        for (PlayerEntity target : client.world.getPlayers()) {
            if (target == client.player) continue;

            UUID id = target.getUuid();
            if (target.getHealth() <= 0.0f) {
                if (handledDeaths.add(id)) spawnBurst(client, target);
            } else {
                handledDeaths.remove(id);
            }
        }
    }

    private void spawnBurst(MinecraftClient client, PlayerEntity target) {
        if (client.world == null) return;
        double x = target.getX();
        double y = target.getY() + target.getHeight() * 0.55;
        double z = target.getZ();

        for (int i = 0; i < 32; i++) {
            double vx = (Math.random() - 0.5) * 0.45;
            double vy = Math.random() * 0.45;
            double vz = (Math.random() - 0.5) * 0.45;
            client.world.addParticle(ParticleTypes.TOTEM_OF_UNDYING, false, false,
                    x, y, z, vx, vy, vz);
        }
    }

    @Override
    protected void onDisable() {
        handledDeaths.clear();
    }
}
