package com.neverbreakfishingrod;

import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.TypedActionResult;

public class FishingRodHandler {

    public static void register() {
        UseItemCallback.EVENT.register((player, world, hand) -> {
            ItemStack stack = player.getStackInHand(hand);

            if (stack.getItem() instanceof FishingRodItem) {
                stack.setDamage(0);
            }

            return TypedActionResult.pass(stack);
        });
    }
}