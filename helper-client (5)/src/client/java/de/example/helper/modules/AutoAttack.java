package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.phys.EntityHitResult;

public class AutoAttack extends Module {
	public AutoAttack() {
		super("AutoAttack", "Schlägt Monster im Fadenkreuz", Category.COMBAT);
	}

	@Override
	public void onTick() {
		if (mc.player == null || mc.gameMode == null) return;
		if (mc.screen != null || mc.player.isUsingItem()) return;
		if (!(mc.hitResult instanceof EntityHitResult hit)) return;
		if (!(hit.getEntity() instanceof Monster) || !hit.getEntity().isAlive()) return;
		if (mc.player.getAttackStrengthScale(0.0f) < 1.0f) return;

		mc.gameMode.attack(mc.player, hit.getEntity());
		mc.player.swing(InteractionHand.MAIN_HAND);
	}
}
