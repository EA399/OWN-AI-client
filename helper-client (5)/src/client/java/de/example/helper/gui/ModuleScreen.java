package de.example.helper.gui;

import de.example.helper.Category;
import de.example.helper.ModuleManager;
import de.example.helper.modules.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class ModuleScreen extends Screen {
	private Category currentCategory = Category.COMBAT;
	private boolean waitingForGuiKey = false;

	private static final int BG = 0xE00D0D12;
	private static final int HEADER = 0xF0161620;
	private static final int ACCENT = 0xFF9B59FF;

	public ModuleScreen() {
		super(Component.literal("Helper Client"));
	}

	@Override
	protected void init() {
		int x = 12;
		for (Category cat : Category.values()) {
			final Category finalCat = cat;
			boolean selected = cat == currentCategory;
			String label = (selected ? "§d§l" : "§7") + cat.name;
			addRenderableWidget(Button.builder(Component.literal(label), b -> {
				currentCategory = finalCat;
				waitingForGuiKey = false;
				rebuildWidgets();
			}).bounds(x, 14, 76, 18).build());
			x += 80;
		}

		List<Module> mods = ModuleManager.getByCategory(currentCategory);
		int y = 48;
		int col = 0;
		for (Module m : mods) {
			String label = (m.enabled ? "§a● " : "§c○ ") + "§f" + m.name;
			int bx = 18 + col * 185;
			addRenderableWidget(Button.builder(Component.literal(label), b -> {
				m.toggle();
				rebuildWidgets();
			}).bounds(bx, y, 175, 18).build());
			col++;
			if (col >= 2) {
				col = 0;
				y += 22;
			}
		}

		String keyName = "RIGHT SHIFT";
		try {
			if (ModuleManager.openGuiKey != null) {
				keyName = ModuleManager.openGuiKey.getTranslatedKeyMessage().getString();
			}
		} catch (Exception ignored) {}

		String bindLabel = waitingForGuiKey ? "§e§lDrücke eine Taste..." : "§dGUI-Key: §f" + keyName;
		addRenderableWidget(Button.builder(Component.literal(bindLabel), b -> {
			waitingForGuiKey = true;
			rebuildWidgets();
		}).bounds(18, height - 52, 160, 18).build());

		addRenderableWidget(Button.builder(Component.literal("§cSchließen"), b -> onClose())
				.bounds(width / 2 - 50, height - 28, 100, 20).build());
	}

	@Override
	public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
		if (waitingForGuiKey) {
			if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
				waitingForGuiKey = false;
				rebuildWidgets();
				return true;
			}
			try {
				if (ModuleManager.openGuiKey != null) {
					ModuleManager.openGuiKey.setKey(InputConstants.getKey(keyCode, scanCode));
					KeyMapping.resetMapping();
					if (minecraft != null && minecraft.options != null) {
						minecraft.options.save();
					}
				}
			} catch (Exception ignored) {}
			waitingForGuiKey = false;
			rebuildWidgets();
			return true;
		}
		return super.keyPressed(keyCode, scanCode, modifiers);
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		graphics.fill(0, 0, width, height, BG);
		graphics.fill(0, 0, width, 36, HEADER);
		graphics.fill(0, 36, width, 38, ACCENT);
		graphics.drawCenteredString(font,
				"§dHelper Client §8| §7" + currentCategory.name + " §8| §f" + ModuleManager.modules.size() + " Modules",
				width / 2, 5, 0xFFFFFF);
		if (waitingForGuiKey) {
			graphics.drawCenteredString(font,
					"§eDrücke die neue Taste für das GUI (ESC = Abbrechen)",
					width / 2, height - 70, 0xFFFF55);
		}
		super.render(graphics, mouseX, mouseY, delta);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}
}
