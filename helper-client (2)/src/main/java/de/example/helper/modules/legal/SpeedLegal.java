package de.example.helper.modules.legal;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.util.math.Vec3d;

public class SpeedLegal extends Module {
    public SpeedLegal() {
        super("SpeedLegal", "Leichte Geschwindigkeitserhöhung (unauffällig)", Category.LEGAL);
    }

    @Override
    public void onTick() {
        if (mc.player == null || !mc.player.isOnGround()) return;
        if (mc.player.isSneaking() || mc.player.isUsingItem()) return;

        Vec3d vel = mc.player.getVelocity();
        double horizontal = Math.sqrt(vel.x * vel.x + vel.z * vel.z);
        if (horizontal > 0.1 && horizontal < 0.4) {
            // Nur leichter Boost, kein extremes Multiplizieren
            mc.player.setVelocity(vel.x * 1.12, vel.y, vel.z * 1.12);
        }
        if (mc.options.forwardKey.isPressed() && !mc.player.isSprinting()) {
            mc.player.setSprinting(true);
        }
    }
}
