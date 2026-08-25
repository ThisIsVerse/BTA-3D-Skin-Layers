package com.verse.bta3dskinlayers;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Bta3dSkinLayers implements ClientModInitializer {
	public static final String MOD_ID = "bta3dskinlayers";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		LOGGER.info("BTA 3D Skin Layers initialized.");
	}
}
