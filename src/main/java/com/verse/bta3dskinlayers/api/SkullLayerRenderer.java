package com.verse.bta3dskinlayers.api;

import com.verse.bta3dskinlayers.client.SkinLayerModels;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.texture.TextureDownloaded;
import net.minecraft.client.render.renderer.GLRenderer;
import org.useless.dragonfly.models.entity.StaticEntityModel;

import java.awt.image.BufferedImage;
import java.util.LinkedHashMap;
import java.util.Map;

public final class SkullLayerRenderer {
	private static final int MAX_MODELS = 64;
	private static final Map<String, CachedModel> MODELS = new LinkedHashMap<>(16, 0.75F, true) {
		@Override
		protected boolean removeEldestEntry(Map.Entry<String, CachedModel> eldest) {
			if (size() <= MAX_MODELS) return false;
			eldest.getValue().model().delete();
			return true;
		}
	};

	private SkullLayerRenderer() {
	}

	public static boolean render(String skinUrl) {
		if (skinUrl == null || skinUrl.isEmpty()) return false;
		String key = skinUrl.replace("http://", "https://");
		TextureDownloaded texture = Minecraft.getMinecraft().textureManager.downloadedTextures.get(key);
		if (texture == null || texture.image == null) return false;
		BufferedImage image = texture.image;
		CachedModel cached = MODELS.get(key);
		if (cached != null && cached.image() != image) {
			MODELS.remove(key);
			cached.model().delete();
			cached = null;
		}
		if (cached == null) {
			cached = new CachedModel(image, SkinLayerModels.buildSkull(image));
			MODELS.put(key, cached);
		}
		StaticEntityModel model = cached.model();
		GLRenderer.pushFrame();
		try {
			GLRenderer.modelM4f().scale(1.0F / 16.0F);
			model.render();
		} finally {
			GLRenderer.popFrame();
		}
		return true;
	}

	private record CachedModel(BufferedImage image, StaticEntityModel model) {
	}
}
