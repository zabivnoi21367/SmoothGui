package ru.smoothgui;

import net.fabricmc.api.ClientModInitializer;

public class SmoothGui implements ClientModInitializer {

    public static final String MOD_ID = "smoothgui";

    @Override
    public void onInitializeClient() {
        System.out.println("[SmoothGui] Mod initialized!");
    }
}
