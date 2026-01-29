package com.neverbreakfishingrod;

import net.fabricmc.api.ModInitializer;

public class NeverBreakFishingRod implements ModInitializer {

    public static final String MOD_ID = "neverbreakfishingrod";

    @Override
    public void onInitialize() {
        System.out.println(MOD_ID + "Never Break Fishing Rod mod loaded!");
        FishingRodHandler.register();
        DurabilityHandler.register();
    }

}