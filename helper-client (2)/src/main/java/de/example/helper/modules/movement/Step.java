package de.example.helper.modules.movement;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class Step extends Module {
    public Step() {
        super("Step", "Hohe Stufen automatisch steigen", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player != null) {
            mc.player.setStepHeight(1.25f);
        }
    }

    @Override
    protected void onDisable() {
        if (mc.player != null) {
            mc.player.setStepHeight(0.6f);
        }
    }
}
