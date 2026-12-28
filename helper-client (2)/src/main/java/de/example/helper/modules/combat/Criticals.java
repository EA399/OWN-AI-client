package de.example.helper.modules.combat;

import de.example.helper.Category;
import de.example.helper.modules.Module;

public class Criticals extends Module {
    public Criticals() {
        super("Criticals", "Versucht kritische Treffer zu erzwingen", Category.COMBAT);
    }

    @Override
    public void onTick() {
        // Placeholder – echte Criticals brauchen Packet-Manipulation
        // Hier nur Flag, dass das Modul aktiv ist
    }
}
