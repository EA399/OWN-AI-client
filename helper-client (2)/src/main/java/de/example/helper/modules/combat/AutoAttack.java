package de.example.helper.modules.combat;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public class AutoAttack extends Module {
    public AutoAttack() {
        super("AutoAttack", "Schlägt Monster im Fadenkreuz automatisch", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (mc.currentScreen != null || mc.player.isUsingItem()) return;
        if (!(mc.crosshairTarget instanceof EntityHitResult hit)) return;
        if (!(hit.getEntity() instanceof Monster) || !hit.getEntity().isAlive()) return;
        if (mc.player.getAttackCooldownProgress(0.0f) < 1.0f) return;

        mc.interactionManager.attackEntity(mc.player, hit.getEntity());
        mc.player.swingHand(Hand.MAIN_HAND);
    }
}
