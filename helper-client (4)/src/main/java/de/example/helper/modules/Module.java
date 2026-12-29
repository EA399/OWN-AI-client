package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;

public abstract class Module {
    public final String name;
    public final String description;
    public final Category category;
    public boolean enabled;
    public KeyBinding keyBinding; // null = kein Keybind

    protected final MinecraftClient mc = MinecraftClient.getInstance();

    public Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.enabled = false;
        this.keyBinding = null; // keine vorgegebenen Keybinds
    }

    public void setKey(int key) {
        this.keyBinding = new KeyBinding(
                "key.helper." + name.toLowerCase().replace(" ", ""),
                InputUtil.Type.KEYSYM,
                key,
                "category.helper." + category.name().toLowerCase()
        );
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean state) {
        if (this.enabled == state) return;
        this.enabled = state;
        if (enabled) {
            onEnable();
            sendMessage(name + " §aON");
        } else {
            onDisable();
            sendMessage(name + " §cOFF");
        }
    }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick() {}
    public void onRenderWorld(float tickDelta) {}
    public void onRenderHud() {}

    protected void sendMessage(String msg) {
        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§7[§bHelper§7] §f" + msg), false);
        }
    }

    public String getDisplayName() {
        return name;
    }
}
