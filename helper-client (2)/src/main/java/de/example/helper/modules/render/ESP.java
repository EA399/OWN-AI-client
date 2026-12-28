package de.example.helper.modules.render;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class ESP extends Module {
    public static boolean active = false;

    public ESP() {
        super("ESP", "Monster Outline (Glow)", Category.RENDER);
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
