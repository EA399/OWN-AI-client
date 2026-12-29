package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class Zoom extends Module {
	public static KeyMapping zoomKey;

	public Zoom() {
		super("Zoom", "Zoom halten", Category.RENDER);
		zoomKey = new KeyMapping("key.helper.zoom", GLFW.GLFW_KEY_C, "category.helper");
	}
}
