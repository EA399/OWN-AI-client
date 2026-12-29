package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class FullBright extends Module {
	public FullBright() {
		super("FullBright", "Volle Helligkeit", Category.RENDER);
	}

	@Override
	public void onTick() {
		if (mc.player == null) return;
		MobEffectInstance effect = mc.player.getEffect(MobEffects.NIGHT_VISION);
		if (effect == null || effect.getDuration() < 300) {
			mc.player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 600, 0, false, false, false));
		}
	}

	@Override
	protected void onDisable() {
		if (mc.player != null) {
			MobEffectInstance effect = mc.player.getEffect(MobEffects.NIGHT_VISION);
			if (effect != null && !effect.showIcon()) {
				mc.player.removeEffect(MobEffects.NIGHT_VISION);
			}
		}
	}
}
