package de.example.helper.gui;

import de.example.helper.Category;
import de.example.helper.ModuleManager;
import de.example.helper.modules.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class ModuleScreen extends Screen {
    private Category currentCategory = Category.COMBAT;
    private boolean waitingForGuiKey = false;

    private static final int BG = 0xE00D0D12;
    private static final int HEADER = 0xF0161620;
    private static final int ACCENT = 0xFF9B59FF;

    public ModuleScreen() {
        super(Text.literal("Helper Client"));
    }

    @Override
    protected void init() {
        int x = 12;
        for (Category cat : Category.values()) {
            final Category finalCat = cat;
            boolean selected = cat == currentCategory;
            String label = (selected ? "§d§l" : "§7") + cat.name;
            addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
                currentCategory = finalCat;
                waitingForGuiKey = false;
                clearAndInit();
            }).dimensions(x, 14, 76, 18).build());
            x += 80;
        }

        List<Module> mods = ModuleManager.getByCategory(currentCategory);
        int y = 48;
        int col = 0;
        for (Module m : mods) {
            String label = (m.enabled ? "§a● " : "§c○ ") + "§f" + m.name;
            int bx = 18 + col * 185;
            addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
                m.toggle();
                clearAndInit();
            }).dimensions(bx, y, 175, 18).build());
            col++;
            if (col >= 2) {
                col = 0;
                y += 22;
            }
        }

        String keyName = "RIGHT SHIFT";
        try {
            if (ModuleManager.openGuiKey != null) {
                keyName = ModuleManager.openGuiKey.getBoundKeyLocalizedText().getString();
            }
        } catch (Exception ignored) {}

        String bindLabel = waitingForGuiKey ? "§e§lDrücke eine Taste..." : "§dGUI-Key: §f" + keyName;
        addDrawableChild(ButtonWidget.builder(Text.literal(bindLabel), b -> {
            waitingForGuiKey = true;
            clearAndInit();
        }).dimensions(18, height - 52, 160, 18).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("§cSchließen"), b -> close())
                .dimensions(width / 2 - 50, height - 28, 100, 20).build());
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (waitingForGuiKey) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                waitingForGuiKey = false;
                clearAndInit();
                return true;
            }
            try {
                if (ModuleManager.openGuiKey != null) {
                    ModuleManager.openGuiKey.setBoundKey(InputUtil.fromKeyCode(keyCode, scanCode));
                    if (client != null && client.options != null) {
                        client.options.write();
                    }
                }
            } catch (Exception ignored) {}
            waitingForGuiKey = false;
            clearAndInit();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, BG);
        context.fill(0, 0, width, 36, HEADER);
        context.fill(0, 36, width, 38, ACCENT);
        context.drawCenteredTextWithShadow(textRenderer,
                "§dHelper Client §8| §7" + currentCategory.name + " §8| §f" + ModuleManager.modules.size() + " Modules",
                width / 2, 5, 0xFFFFFF);
        if (waitingForGuiKey) {
            context.drawCenteredTextWithShadow(textRenderer,
                    "§eDrücke die neue Taste für das GUI (ESC = Abbrechen)",
                    width / 2, height - 70, 0xFFFF55);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
