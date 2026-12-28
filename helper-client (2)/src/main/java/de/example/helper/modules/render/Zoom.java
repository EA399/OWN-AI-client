package de.example.helper.modules.render;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Zoom extends Module {
    public static KeyBinding zoomKey;

    public Zoom() {
        super("Zoom", "Zoom halten", Category.RENDER);
        // Zoom is hold-to-use, so we give it a dedicated key
        zoomKey = new KeyBinding("key.helper.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, "category.helper.render");
    }
}
