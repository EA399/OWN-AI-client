package de.example.helper.modules.combat;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.Hand;

public class KillAura extends Module {
    private static final double RANGE = 4.5;

    public KillAura() {
        super("KillAura", "Greift Monster in Reichweite automatisch an", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null || mc.world == null) return;
        if (mc.currentScreen != null || mc.player.isUsingItem()) return;
        if (mc.player.getAttackCooldownProgress(0.0f) < 1.0f) return;

        LivingEntity target = null;
        double closest = RANGE;

        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof Monster monster)) continue;
            if (!monster.isAlive() || monster == mc.player) continue;
            double dist = mc.player.distanceTo(monster);
            if (dist < closest) {
                closest = dist;
                target = monster;
            }
        }

        if (target != null) {
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
        }
    }
}
