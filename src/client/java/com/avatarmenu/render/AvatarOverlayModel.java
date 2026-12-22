package com.avatarmenu.render;

import com.avatarmenu.ModState;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/**
 * A "ghost" player model: the vanilla cubes are never drawn, only our horns (child of the head)
 * and Korblox leg (child of the right leg). Because it is a real PlayerModel it gets exactly the
 * same pose as the player (walking, sneaking, head turning, Roblox animations).
 */
public class AvatarOverlayModel extends PlayerModel {
	private static final String[] VANILLA = {"head", "hat", "body", "right_arm", "left_arm", "right_leg", "left_leg",
			"ear", "cloak", "left_sleeve", "right_sleeve", "left_pants", "right_pants", "jacket"};

	private final ModelPart hornsRoot, volcanoRoot, legRoot, gearL, gearR;

	public AvatarOverlayModel(ModelPart root) {
		super(root, false);
		ModelPart head = root.getChild("head");
		this.hornsRoot = head.getChild("horns");
		this.volcanoRoot = head.getChild("volcano");
		this.gearL = hornsRoot.getChild("gear_l");
		this.gearR = hornsRoot.getChild("gear_r");
		this.legRoot = root.getChild("right_leg").getChild("korblox");
	}

	public static LayerDefinition createLayer() {
		MeshDefinition mesh = PlayerModel.createMesh(CubeDeformation.NONE, false);
		PartDefinition root = mesh.getRoot();
		buildHorns(root.getChild("head"));
		buildVolcano(root.getChild("head"));
		buildLeg(root.getChild("right_leg"));
		return LayerDefinition.create(mesh, 64, 64);
	}

	private static void buildHorns(PartDefinition head) {
		PartDefinition horns = head.addOrReplaceChild("horns", CubeListBuilder.create(), PartPose.ZERO);

		// brass crown ring that holds the horns
		horns.addOrReplaceChild("crown_f", CubeListBuilder.create().texOffs(0, 6).addBox(-4.5f, -9f, -4.5f, 9, 1, 1), PartPose.ZERO);
		horns.addOrReplaceChild("crown_b", CubeListBuilder.create().texOffs(0, 6).addBox(-4.5f, -9f, 3.5f, 9, 1, 1), PartPose.ZERO);
		horns.addOrReplaceChild("crown_l", CubeListBuilder.create().texOffs(20, 6).addBox(3.5f, -9f, -3.5f, 1, 1, 7), PartPose.ZERO);
		horns.addOrReplaceChild("crown_r", CubeListBuilder.create().texOffs(20, 6).addBox(-4.5f, -9f, -3.5f, 1, 1, 7), PartPose.ZERO);

		for (int side = -1; side <= 1; side += 2) {
			String n = side > 0 ? "l" : "r";
			horns.addOrReplaceChild("cap_" + n, CubeListBuilder.create().texOffs(24, 0).addBox(-2f, -0.5f, -2f, 4, 1, 4),
					PartPose.offset(side * HornGeometry.BASE_X, HornGeometry.BASE_Y, 0));

			// segmented, curved horn: each segment is a child of the previous one
			PartDefinition parent = horns;
			for (int i = 0; i < HornGeometry.ROLL_STEP.length; i++) {
				CubeListBuilder cube = CubeListBuilder.create();
				if (i < 2) cube.texOffs(0, 0).addBox(-1.5f, -2f, -1.5f, 3, 2, 3);
				else if (i < 4) cube.texOffs(12, 0).addBox(-1f, -2f, -1f, 2, 2, 2);
				else cube.texOffs(20, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1);
				float roll = side * HornGeometry.ROLL_STEP[i];
				PartPose pose = i == 0
						? PartPose.offsetAndRotation(side * HornGeometry.BASE_X, HornGeometry.BASE_Y, 0, 0, 0, roll)
						: PartPose.offsetAndRotation(0, -HornGeometry.SEG_LEN, 0, 0, 0, roll);
				parent = parent.addOrReplaceChild("seg" + i + "_" + n, cube, pose);
			}

			// spinning brass gear with a glowing gem, mounted at the front of the crown
			PartDefinition gear = horns.addOrReplaceChild("gear_" + n, CubeListBuilder.create(), PartPose.offset(side * 3.2f, -8.5f, -5.4f));
			gear.addOrReplaceChild("gear_a", CubeListBuilder.create().texOffs(0, 16).addBox(-2.5f, -2.5f, -0.5f, 5, 5, 1), PartPose.ZERO);
			gear.addOrReplaceChild("gear_b", CubeListBuilder.create().texOffs(0, 16).addBox(-2.5f, -2.5f, -0.5f, 5, 5, 1),
					PartPose.offsetAndRotation(0, 0, 0, 0, 0, (float) (Math.PI / 4)));
			gear.addOrReplaceChild("gem_" + n, CubeListBuilder.create().texOffs(12, 16).addBox(-1f, -1f, -1.1f, 2, 2, 1), PartPose.ZERO);
		}
	}

	private static void buildVolcano(PartDefinition head) {
		PartDefinition v = head.addOrReplaceChild("volcano", CubeListBuilder.create(), PartPose.ZERO);
		v.addOrReplaceChild("v1", CubeListBuilder.create().texOffs(0, 42).addBox(-4f, -3f, -4f, 8, 3, 8), PartPose.ZERO);
		v.addOrReplaceChild("v2", CubeListBuilder.create().texOffs(32, 42).addBox(-3f, -6f, -3f, 6, 3, 6), PartPose.ZERO);
		v.addOrReplaceChild("v3", CubeListBuilder.create().texOffs(0, 54).addBox(-2f, -9f, -2f, 4, 3, 4), PartPose.ZERO);
		v.addOrReplaceChild("v4", CubeListBuilder.create().texOffs(16, 54).addBox(-1.5f, -11f, -1.5f, 3, 2, 3), PartPose.ZERO);
		v.addOrReplaceChild("lava", CubeListBuilder.create().texOffs(28, 54).addBox(-1f, -11.6f, -1f, 2, 1, 2), PartPose.ZERO);
	}

	/**
	 * Korblox: the right leg is gone (vanilla leg is hidden by the mixin); only a small shard
	 * hangs at the hip, fading from black to glowing teal.
	 */
	private static void buildLeg(PartDefinition rightLeg) {
		PartDefinition k = rightLeg.addOrReplaceChild("korblox", CubeListBuilder.create(), PartPose.offset(1.2f, 0.5f, 0f));
		PartDefinition s1 = k.addOrReplaceChild("shard1", CubeListBuilder.create().texOffs(0, 24).addBox(-1f, 0f, -0.5f, 2, 3, 1), PartPose.ZERO);
		PartDefinition s2 = s1.addOrReplaceChild("shard2", CubeListBuilder.create().texOffs(8, 24).addBox(-0.5f, 0f, -0.5f, 1, 3, 1), PartPose.offsetAndRotation(0, 3f, 0, 0, 0, 0.06f));
		s2.addOrReplaceChild("shard3", CubeListBuilder.create().texOffs(14, 24).addBox(-0.5f, 0f, -0.5f, 1, 2, 1), PartPose.offsetAndRotation(0, 3f, 0, 0, 0, 0.08f));
	}

	@Override
	public void setupAnim(AvatarRenderState state) {
		super.setupAnim(state);
		// never draw the vanilla cubes, only our extras (skipDraw still renders children)
		ModelPart root = this.root();
		for (String name : VANILLA) {
			if (root.hasChild(name)) root.getChild(name).skipDraw = true;
		}
		hornsRoot.visible = ModState.headless && ModState.headStyle == 0;
		volcanoRoot.visible = ModState.headless && ModState.headStyle == 1;
		legRoot.visible = ModState.korblox;
		gearL.zRot = state.ageInTicks * 0.15f;
		gearR.zRot = -state.ageInTicks * 0.15f;
	}
}
