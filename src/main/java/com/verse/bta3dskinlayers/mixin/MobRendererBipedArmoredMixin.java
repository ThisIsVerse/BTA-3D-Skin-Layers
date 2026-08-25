package com.verse.bta3dskinlayers.mixin;

import net.minecraft.client.render.entity.MobRendererBipedArmored;
import net.minecraft.core.entity.Mob;
import net.minecraft.core.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobRendererBipedArmored.class)
public abstract class MobRendererBipedArmoredMixin {
	@Inject(method = "maxRenderLayer(Lnet/minecraft/core/entity/Mob;)I", at = @At("RETURN"), cancellable = true)
	private void bta3dskinlayers$addPlayerLayer(Mob mob, CallbackInfoReturnable<Integer> cir) {
		if (mob instanceof Player) cir.setReturnValue(5);
	}
}
