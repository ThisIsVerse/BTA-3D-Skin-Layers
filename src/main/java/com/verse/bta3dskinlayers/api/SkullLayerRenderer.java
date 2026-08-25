package com.verse.bta3dskinlayers.api;

import com.verse.bta3dskinlayers.client.SkinLayerModels;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.texture.TextureDownloaded;
import net.minecraft.client.render.renderer.GLRenderer;
import org.useless.dragonfly.models.entity.StaticEntityModel;

import java.util.HashMap;
import java.util.Map;

public final class SkullLayerRenderer {
	private static final Map<String, StaticEntityModel> MODELS = new HashMap<>();

	private SkullLayerRenderer() {
	}

	public static boolean render(String skinUrl) {
		if (skinUrl == null || skinUrl.isEmpty()) return false;
		String key = skinUrl.replace("http://", "https://");
		TextureDownloaded texture = Minecraft.getMinecraft().textureManager.downloadedTextures.get(key);
		if (texture == null || texture.image == null) return false;
		StaticEntityModel model = MODELS.computeIfAbsent(key, ignored -> SkinLayerModels.buildSkull(texture.image));
		GLRenderer.pushFrame();
		try {
			GLRenderer.modelM4f().scale(1.0F / 16.0F);
			model.render();
		} finally {
			GLRenderer.popFrame();
		}
		return true;
	}
}
