package com.verse.bta3dskinlayers.mixin;

import com.verse.bta3dskinlayers.client.SkinLayerModels;
import net.minecraft.client.render.entity.MobRendererPlayer;
import net.minecraft.core.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.useless.dragonfly.models.entity.StaticEntityModel;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobRendererPlayer.class)
public abstract class MobRendererPlayerMixin {
	private static final int SKIN_LAYER = 5;

	@Shadow
	public abstract void loadEntityTexture(Player player);

	@Shadow
	protected abstract StaticEntityModel setupAnimations(Player player, StaticEntityModel model, float partialTick, int layer);

	@Inject(method = "getAndSetupModelForLayer(Lnet/minecraft/core/entity/player/Player;FFI)Lorg/useless/dragonfly/models/entity/StaticEntityModel;", at = @At("HEAD"), cancellable = true)
	private void bta3dskinlayers$renderLayer(Player player, float brightness, float partialTick, int layer, CallbackInfoReturnable<StaticEntityModel> cir) {
		if (layer != SKIN_LAYER) return;
		loadEntityTexture(player);
		StaticEntityModel model = player.slimModel ? SkinLayerModels.ALEX : SkinLayerModels.STEVE;
		model.resetBones();
		model = setupAnimations(player, model, partialTick, layer);
		setVisible(model, "head", player.playerConfig.hatEnabled());
		setVisible(model, "torso", player.playerConfig.jacketEnabled());
		setVisible(model, "leftArm", player.playerConfig.sleeveLeftEnabled());
		setVisible(model, "rightArm", player.playerConfig.sleeveRightEnabled());
		setVisible(model, "leftLeg", player.playerConfig.pantLeftEnabled());
		setVisible(model, "rightLeg", player.playerConfig.pantRightEnabled());
		cir.setReturnValue(model);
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
