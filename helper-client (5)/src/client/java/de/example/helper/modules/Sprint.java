package de.example.helper.modules;

import de.example.helper.Category;

public class Sprint extends Module {
	public Sprint() {
		super("Sprint", "Automatisches Sprinten", Category.MOVEMENT);
	}

	@Override
	public void onTick() {
		if (mc.player == null) return;
		if (mc.options.keyUp.isDown()
				&& !mc.player.isShiftKeyDown()
				&& !mc.player.isUsingItem()
				&& !mc.player.horizontalCollision
				&& mc.player.getFoodData().getFoodLevel() > 6) {
			mc.player.setSprinting(true);
		}
	}
}
