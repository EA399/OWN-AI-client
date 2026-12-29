package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.phys.Vec3;

public class KillAuraLegal extends Module {
	private int cooldown = 0;

	public KillAuraLegal() {
		super("KillAuraLegal", "Langsame Aura, Blickrichtung", Category.LEGAL);
	}

	@Override
	public void onTick() {
		if (mc.player == null || mc.gameMode == null || mc.level == null) return;
		if (mc.screen != null || mc.player.isUsingItem()) return;
		if (cooldown > 0) { cooldown--; return; }
		if (mc.player.getAttackStrengthScale(0.0f) < 0.9f) return;

		LivingEntity target = null;
		double closest = 3.6;

		for (Entity entity : mc.level.entitiesForRendering()) {
			if (!(entity instanceof Monster monster)) continue;
			if (!monster.isAlive() || monster == mc.player) continue;
			double dist = mc.player.distanceTo(monster);
			if (dist >= closest) continue;
			if (!isInFov(monster, 60)) continue;
			closest = dist;
			target = monster;
		}

		if (target != null) {
			mc.gameMode.attack(mc.player, target);
			mc.player.swing(InteractionHand.MAIN_HAND);
			cooldown = 12;
		}
	}

	private boolean isInFov(Entity entity, float maxAngle) {
		Vec3 look = mc.player.getLookAngle();
		Vec3 toTarget = entity.position().add(0, entity.getBbHeight() * 0.5, 0)
				.subtract(mc.player.getEyePosition()).normalize();
		double dot = Math.max(-1, Math.min(1, look.dot(toTarget)));
		double angle = Math.toDegrees(Math.acos(dot));
		return angle <= maxAngle;
	}
}
