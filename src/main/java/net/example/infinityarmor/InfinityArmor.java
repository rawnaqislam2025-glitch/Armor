package net.example.infinityarmor;

import net.fabricmc.api.ModInitializer;

public class InfinityArmor implements ModInitializer {
    public static final String MOD_ID = "infinityarmor";

    @Override
    public void onInitialize() {
        InfinityArmorItems.initialize();
    }
}
