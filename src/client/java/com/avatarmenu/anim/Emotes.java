package com.avatarmenu.anim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

/** Roblox-style emotes. Pick one in the Animations settings; moving or jumping cancels it. */
public final class Emotes {
	public enum Emote {
		WAVE("Wave"), POINT("Point"), CHEER("Cheer"), DANCE("Dance"), LAUGH("Laugh");
		public final String label;
		Emote(String label) { this.label = label; }
	}

	private static Emote current;
	private static long startNs;

	private Emotes() {}

	public static void play(Emote e) { current = e; startNs = System.nanoTime(); }
	public static void stop() { current = null; }
	public static boolean active() { return current != null; }

	public static void tick(Minecraft mc) {
		if (current == null) return;
		LocalPlayer p = mc.player;
		if (p == null) { current = null; return; }
		if (mc.screen != null) return;
		double dx = p.getDeltaMovement().x, dz = p.getDeltaMovement().z;
		if (dx * dx + dz * dz > 0.01 || !p.onGround() || p.isCrouching() || p.isUsingItem()) current = null;
	}

	public static void apply(HumanoidModel<?> m) {
		if (current == null) return;
		float t = (System.nanoTime() - startNs) / 1.0e9f;
		switch (current) {
			case WAVE -> {
				m.rightArm.xRot = 0f;
				m.rightArm.zRot = 2.6f + Mth.sin(t * 9f) * 0.3f;
				m.head.zRot = 0.08f;
			}
			case POINT -> {
				m.rightArm.xRot = -1.5707f;
				m.rightArm.yRot = 0f;
				m.rightArm.zRot = 0f;
				m.leftArm.zRot = -0.2f;
			}
			case CHEER -> {
				float b = Mth.sin(t * 10f) * 0.25f;
				m.rightArm.xRot = -2.9f + b;
				m.leftArm.xRot = -2.9f - b;
				m.rightArm.zRot = 0.35f;
				m.leftArm.zRot = -0.35f;
			}
			case DANCE -> {
				float s = Mth.sin(t * 6f);
				m.body.yRot = s * 0.35f;
				m.head.yRot = -s * 0.3f;
				m.rightArm.xRot = -2.6f + s * 0.5f;
				m.leftArm.xRot = -2.6f - s * 0.5f;
				m.rightArm.zRot = 0.5f + Mth.cos(t * 6f) * 0.2f;
				m.leftArm.zRot = -0.5f + Mth.cos(t * 6f) * 0.2f;
				m.rightArm.yRot = m.body.yRot;
				m.leftArm.yRot = m.body.yRot;
				m.rightLeg.xRot = s * 0.5f;
				m.leftLeg.xRot = -s * 0.5f;
			}
			case LAUGH -> {
				float j = Mth.sin(t * 20f);
				m.body.xRot = 0.12f + j * 0.06f;
				m.head.xRot = -0.3f + j * 0.1f;
				m.rightArm.xRot = -0.7f;
				m.leftArm.xRot = -0.7f;
				m.rightArm.zRot = -0.1f;
				m.leftArm.zRot = 0.1f;
			}
		}
		// keep the hat layer in sync with the head
		m.hat.x = m.head.x;
		m.hat.y = m.head.y;
		m.hat.z = m.head.z;
		m.hat.xRot = m.head.xRot;
		m.hat.yRot = m.head.yRot;
		m.hat.zRot = m.head.zRot;
	}
}
