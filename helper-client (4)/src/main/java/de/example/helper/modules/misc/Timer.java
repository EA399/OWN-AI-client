package de.example.helper.modules.misc;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class Timer extends Module {
    public static float speed = 1.5f;

    public Timer() {
        super("Timer", "Spielgeschwindigkeit erhöhen (Client)", Category.MISC);
    }

    // Actual timer needs mixin into RenderTickCounter / client tick rate
}
