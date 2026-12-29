package de.example.helper.modules.movement;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class Sprint extends Module {
    public Sprint() {
        super("Sprint", "Automatisches Sprinten", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.options.forwardKey.isPressed()
                && !mc.player.isSneaking()
                && !mc.player.isUsingItem()
                && !mc.player.horizontalCollision
                && mc.player.getHungerManager().getFoodLevel() > 6) {
            mc.player.setSprinting(true);
        }
    }
}
