package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.phys.Vec3;

public class SpeedLegal extends Module {
	public SpeedLegal() {
		super("SpeedLegal", "Leichter Speed-Boost", Category.LEGAL);
	}

	@Override
	public void onTick() {
		if (mc.player == null || !mc.player.onGround()) return;
		if (mc.player.isShiftKeyDown() || mc.player.isUsingItem()) return;

		Vec3 vel = mc.player.getDeltaMovement();
		double horizontal = Math.sqrt(vel.x * vel.x + vel.z * vel.z);
		if (horizontal > 0.1 && horizontal < 0.4) {
			mc.player.setDeltaMovement(vel.x * 1.12, vel.y, vel.z * 1.12);
		}
		if (mc.options.keyUp.isDown() && !mc.player.isSprinting()) {
			mc.player.setSprinting(true);
		}
	}
}
