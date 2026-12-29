package de.example.helper.modules;

import de.example.helper.Category;
import de.example.helper.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

public class HUD extends Module {
	private static boolean registered = false;
	private static final int PURPLE = 0xFF9B59FF;
	private static final int GRAY = 0xFFAAAAAA;
	private static final int GREEN = 0xFF55FF55;
	private static final int RED = 0xFFFF5555;
	private static final int WHITE = 0xFFFFFFFF;

	public HUD() {
		super("HUD", "Koordinaten, FPS, Module", Category.RENDER);
		this.enabled = true;

		if (!registered) {
			registered = true;
			HudRenderCallback.EVENT.register((context, tickCounter) -> {
				Module hudMod = ModuleManager.getByName("HUD");
				if (hudMod == null || !hudMod.enabled) return;

				Minecraft client = Minecraft.getInstance();
				if (client.player == null || client.options.hideGui) return;

				int y = 6;
				context.drawString(client.font, "Helper Client", 6, y, PURPLE, true);
				y += 12;

				var pos = client.player.blockPosition();
				context.drawString(client.font,
						"XYZ " + pos.getX() + " " + pos.getY() + " " + pos.getZ(), 6, y, GRAY, true);
				y += 11;

				context.drawString(client.font,
						"FPS " + client.getFps(), 6, y, GRAY, true);
				y += 11;

				ItemStack item = client.player.getMainHandItem();
				if (item.isDamageableItem()) {
					int left = item.getMaxDamage() - item.getDamageValue();
					int color = left < item.getMaxDamage() / 10 ? RED : WHITE;
					context.drawString(client.font, "Durability " + left, 6, y, color, true);
					y += 11;
				}

				y += 6;
				context.drawString(client.font, "Modules", 6, y, PURPLE, true);
				y += 11;

				for (Module m : ModuleManager.modules) {
					if (m.enabled && !(m instanceof HUD)) {
						context.drawString(client.font, "• " + m.name, 6, y, GREEN, true);
						y += 10;
					}
				}
			});
		}
	}
}
