package de.example.helper.modules.combat;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class Velocity extends Module {
    public Velocity() {
        super("Velocity", "Reduziert Knockback stark", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        // Simple client-side velocity reduction when taking knockback
        if (mc.player.hurtTime > 0) {
            mc.player.setVelocity(
                    mc.player.getVelocity().x * 0.15,
                    mc.player.getVelocity().y,
                    mc.player.getVelocity().z * 0.15
            );
        }
    }
}
