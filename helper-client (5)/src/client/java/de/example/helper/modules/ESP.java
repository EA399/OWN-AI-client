package de.example.helper.modules;

import de.example.helper.Category;

public class ESP extends Module {
	public static boolean active = false;

	public ESP() {
		super("ESP", "Monster Outline", Category.RENDER);
	}

	@Override
	protected void onEnable() { active = true; }

	@Override
	protected void onDisable() { active = false; }
}
