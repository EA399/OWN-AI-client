package de.example.helper.mixin;

import de.example.helper.modules.render.ESP;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.Monster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    @Inject(method = "hasOutline", at = @At("HEAD"), cancellable = true)
    private void helper$outline(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (ESP.active && entity instanceof Monster) {
            cir.setReturnValue(true);
        }
    }
}
