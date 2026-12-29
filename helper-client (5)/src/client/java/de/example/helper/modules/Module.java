package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public abstract class Module {
	public final String name;
	public final String description;
	public final Category category;
	public boolean enabled;

	protected final Minecraft mc = Minecraft.getInstance();

	public Module(String name, String description, Category category) {
		this.name = name;
		this.description = description;
		this.category = category;
		this.enabled = false;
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

	protected void sendMessage(String msg) {
		if (mc.player != null) {
			mc.player.displayClientMessage(Component.literal("§7[§dHelper§7] §f" + msg), false);
		}
	}
}
