package de.example.helper.modules.legal;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotemLegal extends Module {
    private int cooldown = 0;
    private static final int DELAY_TICKS = 10;
    private static final float HEALTH_THRESHOLD = 12f;

    public AutoTotemLegal() {
        super("AutoTotemLegal", "Totem nur bei Bedarf + Delay (schwer erkennbar)", Category.LEGAL);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (mc.currentScreen != null) return;
        if (cooldown > 0) { cooldown--; return; }

        if (mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) return;

        boolean needs = mc.player.getHealth() <= HEALTH_THRESHOLD || mc.player.hurtTime > 0;
        if (!needs) return;

        PlayerInventory inv = mc.player.getInventory();
        int totemSlot = -1;
        for (int i = 0; i < inv.size(); i++) {
            if (inv.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                totemSlot = i;
                break;
            }
        }
        if (totemSlot == -1) return;

        int slotId = totemSlot < 9 ? totemSlot + 36 : totemSlot;
        mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, slotId, 40, SlotActionType.SWAP, mc.player);
        cooldown = DELAY_TICKS;
    }
}
