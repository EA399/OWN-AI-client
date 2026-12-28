package de.example.helper.modules.render;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class FullBright extends Module {
    public FullBright() {
        super("FullBright", "Volle Helligkeit / Nachtsicht", Category.RENDER);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        StatusEffectInstance effect = mc.player.getStatusEffect(StatusEffects.NIGHT_VISION);
        if (effect == null || effect.getDuration() < 300) {
            mc.player.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.NIGHT_VISION, 600, 0, false, false, false));
        }
    }

    @Override
    protected void onDisable() {
        if (mc.player != null) {
            StatusEffectInstance effect = mc.player.getStatusEffect(StatusEffects.NIGHT_VISION);
            if (effect != null && !effect.shouldShowIcon()) {
                mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
            }
        }
    }
}
