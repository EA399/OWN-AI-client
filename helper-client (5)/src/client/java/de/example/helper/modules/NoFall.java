package de.example.helper.modules;

import de.example.helper.Category;

public class NoFall extends Module {
	public NoFall() {
		super("NoFall", "Kein Fallschaden", Category.MOVEMENT);
	}

	@Override
	public void onTick() {
		if (mc.player != null) {
			mc.player.fallDistance = 0;
		}
	}
}
