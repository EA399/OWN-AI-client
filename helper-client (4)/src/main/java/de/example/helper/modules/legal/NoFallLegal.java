package de.example.helper.modules.legal;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class NoFallLegal extends Module {
    public NoFallLegal() {
        super("NoFallLegal", "Fallschaden nur ab großer Höhe ignorieren", Category.LEGAL);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        // Erst ab spürbarer Fallhöhe eingreifen
        if (mc.player.fallDistance > 3.5f) {
            mc.player.fallDistance = 0;
        }
    }
}
