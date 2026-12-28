package de.example.helper.modules.movement;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class NoFall extends Module {
    public NoFall() {
        super("NoFall", "Kein Fallschaden", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player != null) {
            mc.player.fallDistance = 0;
        }
    }
}
