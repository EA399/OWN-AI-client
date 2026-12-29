package de.example.helper.modules.player;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotem extends Module {
    public AutoTotem() {
        super("AutoTotem", "Totem automatisch in Offhand", Category.PLAYER);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) return;

        PlayerInventory inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            if (inv.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                // Simple swap attempt
                mc.interactionManager.clickSlot(
                        mc.player.currentScreenHandler.syncId,
                        i < 9 ? i + 36 : i,
                        40, // offhand
                        SlotActionType.SWAP,
                        mc.player
                );
                break;
            }
        }
    }
}
