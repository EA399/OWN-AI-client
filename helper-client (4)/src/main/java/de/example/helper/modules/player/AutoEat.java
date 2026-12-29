package de.example.helper.modules.player;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class AutoEat extends Module {
    public AutoEat() {
        super("AutoEat", "Isst automatisch bei niedrigem Hunger", Category.PLAYER);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (mc.player.getHungerManager().getFoodLevel() > 14) return;
        if (mc.player.isUsingItem()) return;

        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isFood()) {
                mc.player.getInventory().selectedSlot = i;
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                break;
            }
        }
    }
}
