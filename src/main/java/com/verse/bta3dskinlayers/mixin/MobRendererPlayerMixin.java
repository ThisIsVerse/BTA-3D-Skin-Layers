package com.verse.bta3dskinlayers.mixin;

import com.verse.bta3dskinlayers.client.SkinLayerModels;
import net.minecraft.client.render.entity.MobRendererPlayer;
import net.minecraft.client.render.renderer.GLRenderer;
import net.minecraft.client.render.tessellator.TessellatorGeneral;
import net.minecraft.core.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.useless.dragonfly.models.entity.StaticEntityModel;

@Mixin(MobRendererPlayer.class)
public abstract class MobRendererPlayerMixin {
	@Shadow
	public abstract void loadEntityTexture(Player player);

	@Shadow
	protected abstract StaticEntityModel setupAnimations(Player player, StaticEntityModel model, float partialTick, int layer);

	@Shadow
	protected abstract StaticEntityModel getActiveModel(Player player, boolean arms);

	@Inject(method = "drawFirstPersonHand(Lnet/minecraft/client/render/tessellator/TessellatorGeneral;Lnet/minecraft/core/entity/player/Player;Z)V", at = @At(value = "INVOKE", target = "Lorg/useless/dragonfly/models/entity/StaticEntityModel;render()V"))
	private void bta3dskinlayers$hideFirstPersonSleeves(TessellatorGeneral tessellator, Player player, boolean isLeft, CallbackInfo ci) {
		StaticEntityModel model = getActiveModel(player, true);
		setVisible(model, "leftSleeve", false);
		setVisible(model, "rightSleeve", false);
	}

	@Inject(method = "drawFirstPersonHand(Lnet/minecraft/client/render/tessellator/TessellatorGeneral;Lnet/minecraft/core/entity/player/Player;Z)V", at = @At("TAIL"))
	private void bta3dskinlayers$renderFirstPersonArm(TessellatorGeneral tessellator, Player player, boolean isLeft, CallbackInfo ci) {
		boolean enabled = isLeft ? player.playerConfig.sleeveLeftEnabled() : player.playerConfig.sleeveRightEnabled();
		if (!enabled) return;
		loadEntityTexture(player);
		StaticEntityModel model = player.slimModel ? SkinLayerModels.ALEX_ARM : SkinLayerModels.STEVE_ARM;
		model.resetBones();
		setVisible(model, "leftArm", isLeft);
		setVisible(model, "rightArm", !isLeft);
		GLRenderer.pushFrame();
		try {
			model.render();
		} finally {
			GLRenderer.popFrame();
		}
	}

	@Inject(method = "renderAdditional(Lnet/minecraft/client/render/tessellator/TessellatorGeneral;Lnet/minecraft/core/entity/player/Player;F)V", at = @At("TAIL"))
	private void bta3dskinlayers$renderLayers(TessellatorGeneral tessellator, Player player, float partialTick, CallbackInfo ci) {
		loadEntityTexture(player);
		StaticEntityModel model = player.slimModel ? SkinLayerModels.ALEX : SkinLayerModels.STEVE;
		model.resetBones();
		model = setupAnimations(player, model, partialTick, 5);
		setVisible(model, "head", player.playerConfig.hatEnabled());
		setVisible(model, "torso", player.playerConfig.jacketEnabled());
		setVisible(model, "leftArm", player.playerConfig.sleeveLeftEnabled());
		setVisible(model, "rightArm", player.playerConfig.sleeveRightEnabled());
		setVisible(model, "leftLeg", player.playerConfig.pantLeftEnabled());
		setVisible(model, "rightLeg", player.playerConfig.pantRightEnabled());
		GLRenderer.pushFrame();
		try {
			model.render();
		} finally {
			GLRenderer.popFrame();
		}
	}

	@Inject(method = "getAndSetupModelForLayer(Lnet/minecraft/core/entity/player/Player;FFI)Lorg/useless/dragonfly/models/entity/StaticEntityModel;", at = @At("RETURN"))
	private void bta3dskinlayers$hideFlatLayer(Player player, float brightness, float partialTick, int layer, CallbackInfoReturnable<StaticEntityModel> cir) {
		if (layer != 0 || cir.getReturnValue() == null) return;
		StaticEntityModel model = cir.getReturnValue();
		setVisible(model, "hat", false);
		setVisible(model, "jacket", false);
		setVisible(model, "leftSleeve", false);
		setVisible(model, "rightSleeve", false);
		setVisible(model, "leftPant", false);
		setVisible(model, "rightPant", false);
	}

	private static void setVisible(StaticEntityModel model, String bone, boolean visible) {
		if (model.getTransform(bone) != null) model.getTransform(bone).visible = visible;
	}
}
