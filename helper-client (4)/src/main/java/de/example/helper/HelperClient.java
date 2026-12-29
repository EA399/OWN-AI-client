package de.example.helper;

import net.fabricmc.api.ClientModInitializer;

public class HelperClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModuleManager.init();
    }
}
