package de.example.helper.modules.legal;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class KillAuraLegal extends Module {
    private int cooldown = 0;
    private static final double RANGE = 3.6;
    private static final int ATTACK_DELAY = 12; // ~0.6s

    public KillAuraLegal() {
        super("KillAuraLegal", "Langsame Aura, kleine Range, Blickrichtung (legit)", Category.LEGAL);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null || mc.world == null) return;
        if (mc.currentScreen != null || mc.player.isUsingItem()) return;
        if (cooldown > 0) { cooldown--; return; }
        if (mc.player.getAttackCooldownProgress(0.0f) < 0.9f) return;

        LivingEntity target = null;
        double closest = RANGE;

        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof Monster monster)) continue;
            if (!monster.isAlive() || monster == mc.player) continue;
            double dist = mc.player.distanceTo(monster);
            if (dist >= closest) continue;

            // Muss ungefähr in Blickrichtung sein
            if (!isInFov(monster, 60)) continue;

            closest = dist;
            target = monster;
        }

        if (target != null) {
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
            cooldown = ATTACK_DELAY;
        }
    }

    private boolean isInFov(Entity entity, float maxAngle) {
        Vec3d look = mc.player.getRotationVec(1.0f);
        Vec3d toTarget = entity.getPos().add(0, entity.getHeight() * 0.5, 0).subtract(mc.player.getEyePos()).normalize();
        double angle = Math.toDegrees(Math.acos(MathHelper.clamp(look.dotProduct(toTarget), -1, 1)));
        return angle <= maxAngle;
    }
}
