package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.phys.Vec3;

public class Speed extends Module {
	public Speed() {
		super("Speed", "Erhöhte Laufgeschwindigkeit", Category.MOVEMENT);
	}

	@Override
	public void onTick() {
		if (mc.player == null || !mc.player.onGround()) return;
		if (mc.player.isShiftKeyDown() || mc.player.isUsingItem()) return;

		Vec3 vel = mc.player.getDeltaMovement();
		double horizontal = Math.sqrt(vel.x * vel.x + vel.z * vel.z);
		if (horizontal > 0.08) {
			mc.player.setDeltaMovement(vel.x * 1.45, vel.y, vel.z * 1.45);
		}
		if (mc.options.keyUp.isDown()) {
			mc.player.setSprinting(true);
		}
	}
}
