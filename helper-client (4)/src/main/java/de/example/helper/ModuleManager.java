package de.example.helper;

import de.example.helper.modules.Module;
import de.example.helper.modules.combat.*;
import de.example.helper.modules.movement.*;
import de.example.helper.modules.render.*;
import de.example.helper.modules.player.*;
import de.example.helper.modules.misc.*;
import de.example.helper.modules.legal.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();
    public static KeyBinding openGuiKey;

    public static void init() {
        // Combat (blatant)
        add(new AutoAttack());
        add(new KillAura());
        add(new Velocity());
        add(new Criticals());

        // Movement (blatant)
        add(new Fly());
        add(new Speed());
        add(new Sprint());
        add(new NoFall());
        add(new Step());
        add(new Jesus());
        add(new Freecam());

        // Render
        add(new ESP());
        add(new BlockESP());
        add(new FullBright());
        add(new HUD());
        add(new Zoom());
        add(new Tracers());

        // Player
        add(new AutoTotem());
        add(new AutoEat());

        // Legal (schwerer zu erkennen)
        add(new AutoTotemLegal());
        add(new KillAuraLegal());
        add(new SpeedLegal());
        add(new VelocityLegal());
        add(new NoFallLegal());
        add(new SprintLegal());

        // Misc
        add(new Timer());

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.helper.opengui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.helper"
        ));

        if (Zoom.zoomKey != null) {
            KeyBindingHelper.registerKeyBinding(Zoom.zoomKey);
        }

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new de.example.helper.gui.ModuleScreen());
                }
            }

            for (Module m : modules) {
                if (m.enabled) {
                    m.onTick();
                }
            }
        });
    }

    private static void add(Module m) {
        modules.add(m);
    }

    public static List<Module> getByCategory(Category cat) {
        List<Module> list = new ArrayList<>();
        for (Module m : modules) {
            if (m.category == cat) list.add(m);
        }
        return list;
    }

    public static Module getByName(String name) {
        for (Module m : modules) {
            if (m.name.equalsIgnoreCase(name)) return m;
        }
        return null;
    }
}
