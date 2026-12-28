package de.example.helper.modules.movement;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.util.math.Vec3d;

public class Fly extends Module {
    public Fly() {
        super("Fly", "Kreativ-Flug (Client-Side)", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;

        mc.player.getAbilities().allowFlying = true;
        mc.player.getAbilities().flying = true;

        double speed = 0.85;
        double y = 0;

        if (mc.options.jumpKey.isPressed()) y = 0.5;
        else if (mc.options.sneakKey.isPressed()) y = -0.5;

        double forward = 0, strafe = 0;
        if (mc.options.forwardKey.isPressed()) forward += 1;
        if (mc.options.backKey.isPressed()) forward -= 1;
        if (mc.options.leftKey.isPressed()) strafe += 1;
        if (mc.options.rightKey.isPressed()) strafe -= 1;

        if (forward != 0 || strafe != 0) {
            float yaw = mc.player.getYaw();
            double rad = Math.toRadians(yaw);
            double mx = (-Math.sin(rad) * forward + Math.cos(rad) * strafe) * speed;
            double mz = (Math.cos(rad) * forward + Math.sin(rad) * strafe) * speed;
            mc.player.setVelocity(mx, y, mz);
        } else {
            mc.player.setVelocity(0, y, 0);
        }
    }

    @Override
    protected void onDisable() {
        if (mc.player != null) {
            mc.player.getAbilities().flying = false;
            if (!mc.player.isCreative() && !mc.player.isSpectator()) {
                mc.player.getAbilities().allowFlying = false;
            }
        }
    }
}
