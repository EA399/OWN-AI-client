package de.example.helper.modules.render;

import de.example.helper.Category;
import de.example.helper.ModuleManager;
import de.example.helper.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;

public class HUD extends Module {
    private static boolean registered = false;

    // Meteor-ähnliche Farben
    private static final int PURPLE = 0xFF9B59FF;
    private static final int WHITE  = 0xFFFFFFFF;
    private static final int GRAY   = 0xFFAAAAAA;
    private static final int GREEN  = 0xFF55FF55;
    private static final int RED    = 0xFFFF5555;

    public HUD() {
        super("HUD", "Koordinaten, FPS, aktive Module", Category.RENDER);
        this.enabled = true;

        if (!registered) {
            registered = true;
            HudRenderCallback.EVENT.register((context, tickCounter) -> {
                Module hudMod = ModuleManager.getByName("HUD");
                if (hudMod == null || !hudMod.enabled) return;

                MinecraftClient client = MinecraftClient.getInstance();
                if (client.player == null || client.options.hudHidden) return;

                int y = 6;

                context.drawTextWithShadow(client.textRenderer, "Helper Client", 6, y, PURPLE);
                y += 12;

                var pos = client.player.getBlockPos();
                context.drawTextWithShadow(client.textRenderer,
                        "XYZ §f" + pos.getX() + " " + pos.getY() + " " + pos.getZ(), 6, y, GRAY);
                y += 11;

                context.drawTextWithShadow(client.textRenderer,
                        "FPS §f" + client.getCurrentFps() + " §8| §7" + client.player.getHorizontalFacing().asString(), 6, y, GRAY);
                y += 11;

                ItemStack item = client.player.getMainHandStack();
                if (item.isDamageable()) {
                    int left = item.getMaxDamage() - item.getDamage();
                    int color = left < item.getMaxDamage() / 10 ? RED : WHITE;
                    context.drawTextWithShadow(client.textRenderer, "Durability §f" + left, 6, y, color);
                    y += 11;
                }

                y += 6;
                context.drawTextWithShadow(client.textRenderer, "Modules", 6, y, PURPLE);
                y += 11;

                for (Module m : ModuleManager.modules) {
                    if (m.enabled && !(m instanceof HUD)) {
                        context.drawTextWithShadow(client.textRenderer, "● " + m.name, 6, y, GREEN);
                        y += 10;
                    }
                }
            });
        }
    }
}
