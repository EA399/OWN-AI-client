package de.example.helper.modules.legal;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class VelocityLegal extends Module {
    public VelocityLegal() {
        super("VelocityLegal", "Leichte Knockback-Reduktion (nicht 100%)", Category.LEGAL);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.player.hurtTime > 0 && mc.player.hurtTime < 8) {
            // Nur teilweise reduzieren
            mc.player.setVelocity(
                    mc.player.getVelocity().x * 0.55,
                    mc.player.getVelocity().y,
                    mc.player.getVelocity().z * 0.55
            );
        }
    }
}
