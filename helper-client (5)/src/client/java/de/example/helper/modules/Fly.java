package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.phys.Vec3;

public class Fly extends Module {
	public Fly() {
		super("Fly", "Kreativ-Flug (Client-Side)", Category.MOVEMENT);
	}

	@Override
	public void onTick() {
		if (mc.player == null) return;

		mc.player.getAbilities().mayfly = true;
		mc.player.getAbilities().flying = true;

		double speed = 0.85;
		double y = 0;
		if (mc.options.keyJump.isDown()) y = 0.5;
		else if (mc.options.keyShift.isDown()) y = -0.5;

		double forward = 0, strafe = 0;
		if (mc.options.keyUp.isDown()) forward += 1;
		if (mc.options.keyDown.isDown()) forward -= 1;
		if (mc.options.keyLeft.isDown()) strafe += 1;
		if (mc.options.keyRight.isDown()) strafe -= 1;

		if (forward != 0 || strafe != 0) {
			float yaw = mc.player.getYRot();
			double rad = Math.toRadians(yaw);
			double mx = (-Math.sin(rad) * forward + Math.cos(rad) * strafe) * speed;
			double mz = (Math.cos(rad) * forward + Math.sin(rad) * strafe) * speed;
			mc.player.setDeltaMovement(mx, y, mz);
		} else {
			mc.player.setDeltaMovement(0, y, 0);
		}
	}

	@Override
	protected void onDisable() {
		if (mc.player != null) {
			mc.player.getAbilities().flying = false;
			if (!mc.player.isCreative() && !mc.player.isSpectator()) {
				mc.player.getAbilities().mayfly = false;
			}
		}
	}
}
