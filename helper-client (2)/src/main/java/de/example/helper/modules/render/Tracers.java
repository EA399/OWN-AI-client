package de.example.helper.modules.render;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class Tracers extends Module {
    public static boolean active = false;

    public Tracers() {
        super("Tracers", "Linien zu Monstern", Category.RENDER);
    }

    @Override
    protected void onEnable() {
        active = true;
    }

    @Override
    protected void onDisable() {
        active = false;
    }
}
