package com.verse.bta3dskinlayers.client;

import net.minecraft.core.util.helper.Direction;
import net.minecraft.client.render.renderer.GLRenderer;
import net.minecraft.client.render.renderer.State;
import org.joml.primitives.AABBdc;
import org.lwjgl.opengl.GL41;
import org.useless.dragonfly.data.entity.mojang.Bone;
import org.useless.dragonfly.data.entity.mojang.Cube;
import org.useless.dragonfly.data.entity.mojang.EntityGeometryMojangData;
import org.useless.dragonfly.data.entity.mojang.Face;
import org.useless.dragonfly.models.entity.StaticEntityModel;

import java.awt.image.BufferedImage;

public final class SkinLayerModels {
	private static final double DEPTH = 0.45;

	public static final StaticEntityModel STEVE = build(false);
	public static final StaticEntityModel ALEX = build(true);
	public static final StaticEntityModel STEVE_ARM = buildArm(false);
	public static final StaticEntityModel ALEX_ARM = buildArm(true);

	private SkinLayerModels() {
	}

	private static StaticEntityModel buildArm(boolean slim) {
		EntityGeometryMojangData.Builder model = new EntityGeometryMojangData.Builder(3, 3)
			.setTextureSize(64, 64)
			.setVisualBoundsOffset(0, 1.5, 0);

		if (slim) {
			Bone.Builder rightArm = new Bone.Builder("rightArm").setPivot(-5, 22, 0);
			addBoxPixels(rightArm, -7, 12, -2, 3, 12, 4, new Uv(44, 36), new Uv(51, 36), new Uv(40, 36), new Uv(47, 36), new Uv(44, 32), new Uv(47, 32));
			model.addBone(rightArm);
			Bone.Builder leftArm = new Bone.Builder("leftArm").setPivot(5, 22, 0);
			addBoxPixels(leftArm, 4, 12, -2, 3, 12, 4, new Uv(52, 52), new Uv(59, 52), new Uv(48, 52), new Uv(55, 52), new Uv(52, 48), new Uv(55, 48));
			model.addBone(leftArm);
		} else {
			Bone.Builder rightArm = new Bone.Builder("rightArm").setPivot(-5, 22, 0);
			addBoxPixels(rightArm, -8, 12, -2, 4, 12, 4, new Uv(44, 36), new Uv(52, 36), new Uv(40, 36), new Uv(48, 36), new Uv(44, 32), new Uv(48, 32));
			model.addBone(rightArm);
			Bone.Builder leftArm = new Bone.Builder("leftArm").setPivot(5, 22, 0);
			addBoxPixels(leftArm, 4, 12, -2, 4, 12, 4, new Uv(52, 52), new Uv(60, 52), new Uv(48, 52), new Uv(56, 52), new Uv(52, 48), new Uv(56, 48));
			model.addBone(leftArm);
		}

		StaticEntityModel built = model.build(slim ? "geometry.bta3dskinlayers.alex.arm" : "geometry.bta3dskinlayers.steve.arm").asModel(0);
		return new CutoutModel(built);
	}

	private static StaticEntityModel build(boolean slim) {
		EntityGeometryMojangData.Builder model = new EntityGeometryMojangData.Builder(3, 3)
			.setTextureSize(64, 64)
			.setVisualBoundsOffset(0, 1.5, 0);

		model.addBone(new Bone.Builder("waist").setPivot(0, 12, 0));
		model.addBone(new Bone.Builder("body").setParent("waist").setPivot(0, 24, 0));

		Bone.Builder torso = new Bone.Builder("torso").setParent("body").setPivot(0, 24, 0);
		addBoxPixels(torso, -4, 12, -2, 8, 12, 4, new Uv(20, 36), new Uv(32, 36), new Uv(16, 36), new Uv(28, 36), new Uv(20, 32), new Uv(28, 32));
		model.addBone(torso);

		int armWidth = slim ? 3 : 4;
		double rightArmX = slim ? -7 : -8;
		double leftArmX = 4;
		Bone.Builder rightArm = new Bone.Builder("rightArm").setParent("torso").setPivot(-5, 22, 0);
		if (slim) addBoxPixels(rightArm, rightArmX, 12, -2, armWidth, 12, 4, new Uv(44, 36), new Uv(51, 36), new Uv(40, 36), new Uv(47, 36), new Uv(44, 32), new Uv(47, 32));
		else addBoxPixels(rightArm, rightArmX, 12, -2, armWidth, 12, 4, new Uv(44, 36), new Uv(52, 36), new Uv(40, 36), new Uv(48, 36), new Uv(44, 32), new Uv(48, 32));
		model.addBone(rightArm);

		Bone.Builder leftArm = new Bone.Builder("leftArm").setParent("torso").setPivot(5, 22, 0);
		if (slim) addBoxPixels(leftArm, leftArmX, 12, -2, armWidth, 12, 4, new Uv(52, 52), new Uv(59, 52), new Uv(48, 52), new Uv(55, 52), new Uv(52, 48), new Uv(55, 48));
		else addBoxPixels(leftArm, leftArmX, 12, -2, armWidth, 12, 4, new Uv(52, 52), new Uv(60, 52), new Uv(48, 52), new Uv(56, 52), new Uv(52, 48), new Uv(56, 48));
		model.addBone(leftArm);

		Bone.Builder head = new Bone.Builder("head").setParent("body").setPivot(0, 24, 0);
		addBoxPixels(head, -4, 24, -4, 8, 8, 8, new Uv(40, 8), new Uv(56, 8), new Uv(32, 8), new Uv(48, 8), new Uv(40, 0), new Uv(48, 0));
		model.addBone(head);

		Bone.Builder rightLeg = new Bone.Builder("rightLeg").setParent("body").setPivot(-1.9, 12, 0);
		addBoxPixels(rightLeg, -4, 0, -2, 4, 12, 4, new Uv(4, 36), new Uv(12, 36), new Uv(0, 36), new Uv(8, 36), new Uv(4, 32), new Uv(8, 32));
		model.addBone(rightLeg);

		Bone.Builder leftLeg = new Bone.Builder("leftLeg").setParent("body").setPivot(1.9, 12, 0);
		addBoxPixels(leftLeg, 0, 0, -2, 4, 12, 4, new Uv(4, 52), new Uv(12, 52), new Uv(0, 52), new Uv(8, 52), new Uv(4, 48), new Uv(8, 48));
		model.addBone(leftLeg);

		StaticEntityModel built = model.build(slim ? "geometry.bta3dskinlayers.alex" : "geometry.bta3dskinlayers.steve").asModel(0);
		return new CutoutModel(built);
	}

	public static StaticEntityModel buildSkull(BufferedImage skin) {
		EntityGeometryMojangData.Builder model = new EntityGeometryMojangData.Builder(1, 1)
			.setTextureSize(64, 64)
			.setVisualBoundsOffset(0, 0.25, 0);
		Bone.Builder head = new Bone.Builder("head").setPivot(0, 0, 0);
		addBoxPixels(head, -4, 0, -4, 8, 8, 8, new Uv(8, 8), new Uv(24, 8), new Uv(0, 8), new Uv(16, 8), new Uv(8, 0), new Uv(16, 0), skin);
		model.addBone(head);
		return new CutoutModel(model.build("geometry.bta3dskinlayers.skull").asModel(0));
	}

	private static void addBoxPixels(Bone.Builder bone, double x, double y, double z, int width, int height, int depth,
		Uv front, Uv back, Uv left, Uv right, Uv top, Uv bottom) {
		addBoxPixels(bone, x, y, z, width, height, depth, front, back, left, right, top, bottom, null);
	}

	private static void addBoxPixels(Bone.Builder bone, double x, double y, double z, int width, int height, int depth,
		Uv front, Uv back, Uv left, Uv right, Uv top, Uv bottom, BufferedImage skin) {
		for (int py = 0; py < height; py++) {
			for (int px = 0; px < width; px++) {
				if (opaque(skin, front, px, py)) {
					pixel(bone, x + px, y + height - py - 1, z - DEPTH, 1, 1, DEPTH, front.u + px, front.v + py);
				}
				if (opaque(skin, back, px, py)) {
					pixel(bone, x + width - px - 1, y + height - py - 1, z + depth, 1, 1, DEPTH, back.u + px, back.v + py);
				}
			}
		}
		for (int py = 0; py < height; py++) {
			for (int pz = 0; pz < depth; pz++) {
				if (opaque(skin, left, pz, py)) {
					pixel(bone, x - DEPTH, y + height - py - 1, z + depth - pz - 1, DEPTH, 1, 1, left.u + pz, left.v + py);
				}
				if (opaque(skin, right, pz, py)) {
					pixel(bone, x + width, y + height - py - 1, z + pz, DEPTH, 1, 1, right.u + pz, right.v + py);
				}
			}
		}
		for (int pz = 0; pz < depth; pz++) {
			for (int px = 0; px < width; px++) {
				if (opaque(skin, top, px, pz)) {
					pixel(bone, x + px, y + height, z + depth - pz - 1, 1, DEPTH, 1, top.u + px, top.v + pz);
				}
				if (opaque(skin, bottom, px, pz)) {
					pixel(bone, x + width - px - 1, y - DEPTH, z + depth - pz - 1, 1, DEPTH, 1, bottom.u + px, bottom.v + pz);
				}
			}
		}
	}

	private static boolean opaque(BufferedImage skin, Uv region, int x, int y) {
		if (skin == null) return x >= 0 && y >= 0;
		int u = region.u + x;
		int v = region.v + y;
		if (x < 0 || y < 0 || u < 0 || v < 0 || u >= skin.getWidth() || v >= skin.getHeight()) return false;
		return ((skin.getRGB(u, v) >>> 24) & 255) >= 16;
	}

	private static void pixel(Bone.Builder bone, double x, double y, double z, double width, double height, double depth, int u, int v) {
		Cube.Builder cube = new Cube.Builder(x, y, z, width, height, depth);
		for (Direction direction : Direction.values()) {
			cube.setFace(direction, new Face.Builder(u + 0.125, v + 0.125, 0.75, 0.75));
		}
		bone.addCube(cube);
	}

	private record Uv(int u, int v) {
	}

	private static final class CutoutModel implements StaticEntityModel {
		private final StaticEntityModel delegate;

		private CutoutModel(StaticEntityModel delegate) {
			this.delegate = delegate;
		}

		@Override
		public void resetBones() {
			delegate.resetBones();
		}

		@Override
		public org.useless.dragonfly.models.entity.BoneTransform getTransform(String name) {
			return delegate.getTransform(name);
		}

		@Override
		public AABBdc visibleBounds() {
			return delegate.visibleBounds();
		}

		@Override
		public void translateToBone(String name) {
			delegate.translateToBone(name);
		}

		@Override
		public void render() {
			float oldAlphaTest = GLRenderer.getAlphaTest();
			boolean cullFace = GL41.glIsEnabled(GL41.GL_CULL_FACE);
			GLRenderer.setAlphaTest(0.1F);
			GLRenderer.disableState(State.CULL_FACE);
			try {
				delegate.render();
			} finally {
				GLRenderer.setAlphaTest(oldAlphaTest);
				if (cullFace) GLRenderer.enableState(State.CULL_FACE);
				else GLRenderer.disableState(State.CULL_FACE);
			}
		}

		@Override
		public void delete() {
			delegate.delete();
		}
	}
}
