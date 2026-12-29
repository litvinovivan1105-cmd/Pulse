package ru.pulse.client.module.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import ru.pulse.client.module.Category;
import ru.pulse.client.module.Module;

/** Selects the fastest item in the hotbar for the block under the crosshair. */
public final class AutoToolModule extends Module {
    public AutoToolModule() {
        super("AutoTool", "Automatically selects the best hotbar tool for the targeted block.", Category.PLAYER);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null || client.crosshairTarget == null) return;
        if (client.crosshairTarget.getType() != HitResult.Type.BLOCK) return;

        BlockHitResult hit = (BlockHitResult) client.crosshairTarget;
        var state = client.world.getBlockState(hit.getBlockPos());
        float bestSpeed = 1.0f;
        int bestSlot = client.player.getInventory().getSelectedSlot();

        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = client.player.getInventory().getStack(slot);
            float speed = stack.getMiningSpeedMultiplier(state);
            if (speed > bestSpeed) {
                bestSpeed = speed;
                bestSlot = slot;
            }
        }

        client.player.getInventory().setSelectedSlot(bestSlot);
    }
}
