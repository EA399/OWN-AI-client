package de.example.helper.modules.movement;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.util.math.Vec3d;

public class Speed extends Module {
    public Speed() {
        super("Speed", "Erhöhte Laufgeschwindigkeit", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || !mc.player.isOnGround()) return;
        if (mc.player.isSneaking() || mc.player.isUsingItem()) return;

        Vec3d vel = mc.player.getVelocity();
        double horizontal = Math.sqrt(vel.x * vel.x + vel.z * vel.z);
        if (horizontal > 0.08) {
            mc.player.setVelocity(vel.x * 1.45, vel.y, vel.z * 1.45);
        }
        if (mc.options.forwardKey.isPressed()) {
            mc.player.setSprinting(true);
        }
    }
}
