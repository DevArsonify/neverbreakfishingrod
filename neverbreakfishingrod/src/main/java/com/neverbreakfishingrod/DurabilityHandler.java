package com.neverbreakfishingrod;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.item.FishingRodItem;
import net.minecraft.server.network.ServerPlayerEntity;

public class DurabilityHandler {

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                player.getInventory().main.forEach(stack -> {
                    if (stack.getItem() instanceof FishingRodItem) {
                        stack.setDamage(0);
                    }
                });
            }
        });
    }
}