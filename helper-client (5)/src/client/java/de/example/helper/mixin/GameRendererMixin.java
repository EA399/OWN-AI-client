package de.example.helper.mixin;

import de.example.helper.modules.Zoom;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	@Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
	private void helper$zoom(Camera camera, float partialTick, boolean useFovSetting,
	                         CallbackInfoReturnable<Double> cir) {
		if (Zoom.zoomKey != null && Zoom.zoomKey.isDown()) {
			cir.setReturnValue(cir.getReturnValue() / 4.0);
		}
	}
}
