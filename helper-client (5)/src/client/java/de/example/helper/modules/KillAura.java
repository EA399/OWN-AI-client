package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;

public class KillAura extends Module {
	private static final double RANGE = 4.5;

	public KillAura() {
		super("KillAura", "Greift Monster in der Nähe an", Category.COMBAT);
	}

	@Override
	public void onTick() {
		if (mc.player == null || mc.gameMode == null || mc.level == null) return;
		if (mc.screen != null || mc.player.isUsingItem()) return;
		if (mc.player.getAttackStrengthScale(0.0f) < 1.0f) return;

		LivingEntity target = null;
		double closest = RANGE;

		for (Entity entity : mc.level.entitiesForRendering()) {
			if (!(entity instanceof Monster monster)) continue;
			if (!monster.isAlive() || monster == mc.player) continue;
			double dist = mc.player.distanceTo(monster);
			if (dist < closest) {
				closest = dist;
				target = monster;
			}
		}

		if (target != null) {
			mc.gameMode.attack(mc.player, target);
			mc.player.swing(InteractionHand.MAIN_HAND);
		}
	}
}
