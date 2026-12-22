package com.avatarmenu.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.avatarmenu.ModState;
import com.avatarmenu.anim.Emotes;
import com.avatarmenu.anim.RobloxAnimator;
import com.avatarmenu.render.AvatarOverlayLayer;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

/**
 * Runs after every humanoid pose (player, armor models, our ghost model).
 * Hides head / right leg on your own player and applies the Roblox-style poses.
 */
@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin {
	@Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"))
	private void avatarmenu$afterSetupAnim(HumanoidRenderState state, CallbackInfo ci) {
		if (!(state instanceof AvatarRenderState avatar)) return;
		HumanoidModel<?> m = (HumanoidModel<?>) (Object) this;
		boolean local = AvatarOverlayLayer.isLocal(avatar);

		// Hide Armor: armor pieces are plain HumanoidModels (the player/ghost models are PlayerModels)
		if (!(m instanceof PlayerModel)) {
			boolean hideAll = local && ModState.hideArmor;
			m.head.skipDraw = hideAll;
			m.hat.skipDraw = hideAll;
			m.body.skipDraw = hideAll;
			m.rightArm.skipDraw = hideAll;
			m.leftArm.skipDraw = hideAll;
			m.rightLeg.skipDraw = hideAll;
			m.leftLeg.skipDraw = hideAll;
			if (hideAll) return;
		}

		// skipDraw hides a part's own cubes (and keeps children, which our ghost model needs)
		boolean hideHead = local && ModState.headless;
		boolean hideLeg = local && ModState.korblox;
		m.head.skipDraw = hideHead;
		m.hat.skipDraw = hideHead;
		m.rightLeg.skipDraw = hideLeg;
		ModelPart root = m.root();
		if (root.hasChild("right_pants")) root.getChild("right_pants").skipDraw = hideLeg;

		if (local) {
			if (Emotes.active()) {
				Emotes.apply(m);
			} else if (ModState.animations) {
				RobloxAnimator.apply(m, avatar);
			}
		}
	}
}
