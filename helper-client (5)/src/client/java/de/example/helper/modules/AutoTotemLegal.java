package de.example.helper.modules;

import de.example.helper.Category;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Items;
import net.minecraft.world.inventory.ClickType;

public class AutoTotemLegal extends Module {
	private int cooldown = 0;

	public AutoTotemLegal() {
		super("AutoTotemLegal", "Totem nur bei Bedarf + Delay", Category.LEGAL);
	}

	@Override
	public void onTick() {
		if (mc.player == null || mc.gameMode == null) return;
		if (mc.screen != null) return;
		if (cooldown > 0) { cooldown--; return; }
		if (mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;
		if (mc.player.getHealth() > 12f && mc.player.hurtTime <= 0) return;

		Inventory inv = mc.player.getInventory();
		for (int i = 0; i < inv.getContainerSize(); i++) {
			if (inv.getItem(i).is(Items.TOTEM_OF_UNDYING)) {
				int slotId = i < 9 ? i + 36 : i;
				mc.gameMode.handleInventoryMouseClick(
						mc.player.containerMenu.containerId, slotId, 40, ClickType.SWAP, mc.player);
				cooldown = 10;
				break;
			}
		}
	}
}
