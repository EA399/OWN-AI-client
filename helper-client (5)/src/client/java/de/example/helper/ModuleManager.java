package de.example.helper;

import de.example.helper.gui.ModuleScreen;
import de.example.helper.modules.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
	public static final List<Module> modules = new ArrayList<>();
	public static KeyMapping openGuiKey;

	public static void init() {
		add(new de.example.helper.modules.AutoAttack());
		add(new de.example.helper.modules.KillAura());
		add(new de.example.helper.modules.Fly());
		add(new de.example.helper.modules.Speed());
		add(new de.example.helper.modules.Sprint());
		add(new de.example.helper.modules.NoFall());
		add(new de.example.helper.modules.ESP());
		add(new de.example.helper.modules.FullBright());
		add(new de.example.helper.modules.HUD());
		add(new de.example.helper.modules.Zoom());
		add(new de.example.helper.modules.AutoTotem());
		add(new de.example.helper.modules.AutoTotemLegal());
		add(new de.example.helper.modules.KillAuraLegal());
		add(new de.example.helper.modules.SpeedLegal());

		openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
				"key.helper.opengui",
				GLFW.GLFW_KEY_RIGHT_SHIFT,
				"category.helper"
		));

		if (Zoom.zoomKey != null) {
			KeyBindingHelper.registerKeyBinding(Zoom.zoomKey);
		}

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openGuiKey.consumeClick()) {
				if (client.screen == null) {
					client.setScreen(new ModuleScreen());
				}
			}
			for (Module m : modules) {
				if (m.enabled) m.onTick();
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
