package de.example.helper.modules.legal;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class SprintLegal extends Module {
    public SprintLegal() {
        super("SprintLegal", "Auto-Sprint (sehr unauffällig)", Category.LEGAL);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.options.forwardKey.isPressed()
                && !mc.player.isSneaking()
                && !mc.player.isUsingItem()
                && !mc.player.horizontalCollision
                && mc.player.getHungerManager().getFoodLevel() > 6
                && !mc.player.isSprinting()) {
            mc.player.setSprinting(true);
        }
    }
}
