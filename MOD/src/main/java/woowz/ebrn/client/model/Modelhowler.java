package woowz.ebrn.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 4.9.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelhowler<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("ebr", "modelhowler"), "main");
	public final ModelPart leg_r;
	public final ModelPart torso;
	public final ModelPart arm_r;
	public final ModelPart arm_l;
	public final ModelPart head;
	public final ModelPart leg_l;

	public Modelhowler(ModelPart root) {
		this.leg_r = root.getChild("leg_r");
		this.torso = root.getChild("torso");
		this.arm_r = root.getChild("arm_r");
		this.arm_l = root.getChild("arm_l");
		this.head = root.getChild("head");
		this.leg_l = root.getChild("leg_l");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition leg_r = partdefinition.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-2.3423F, 6.9252F, -0.3608F));
		PartDefinition cube_r1 = leg_r.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(58, 0).addBox(-4.5317F, 3.9214F, 0.0F, 3.0F, 17.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(28, 24).addBox(-3.5317F, 3.9214F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.303F, -3.8949F, 0.8108F, -0.1571F, 0.0F, 0.0873F));
		PartDefinition cube_r2 = leg_r.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(32, 20).addBox(-2.3F, -0.5F, -3.2F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.6577F, 16.5748F, -3.8892F, 0.0F, 1.0297F, 0.0F));
		PartDefinition torso = partdefinition.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offset(-0.1939F, 24.4524F, 0.295F));
		PartDefinition cube_r3 = torso.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 37).addBox(2.3447F, 7.144F, -3.5697F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.8943F, -25.5476F, 3.0894F, 0.4073F, 0.0863F, 0.4575F));
		PartDefinition cube_r4 = torso.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(12, 24).addBox(-3.0F, 0.5F, -2.9F, 6.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(24, 37)
				.addBox(1.0F, -4.5F, -1.6F, 2.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(12, 37).addBox(0.0F, -4.5F, -1.9F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.607F, -21.9694F, 1.955F, -0.2773F, -0.0336F, -0.2048F));
		PartDefinition cube_r5 = torso.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(8, 17).addBox(0.2335F, -15.5446F, -1.6344F, 1.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-2.7665F, -11.5446F, -5.6344F, 8.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.8943F, -25.5476F, 3.0894F, 0.1197F, -0.0243F, 0.1993F));
		PartDefinition cube_r6 = torso.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(40, 0).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.3266F, -40.1553F, -0.5584F, -0.2388F, -0.0524F, 1.3589F));
		PartDefinition cube_r7 = torso.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(31, 8).addBox(-8.5493F, -5.5377F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.5545F, -29.4977F, 0.455F, -0.2358F, 0.0647F, 1.8337F));
		PartDefinition arm_r = partdefinition.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-5.3487F, -15.1087F, -0.7971F));
		PartDefinition cube_r8 = arm_r.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(32, 35).addBox(6.2618F, -27.7085F, -1.5F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(21, 0)
				.addBox(7.2618F, -7.7085F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(0, 17).addBox(6.2618F, -22.7085F, -0.5F, 1.0F, 35.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.7094F, 10.0634F, 1.5471F, 0.013F, 0.244F, -3.0876F));
		PartDefinition arm_l = partdefinition.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(5.6628F, -11.799F, 2.1701F));
		PartDefinition cube_r9 = arm_l.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(35, 8).addBox(-7.6591F, -29.6083F, -1.5F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-8.6591F, -11.6083F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(4, 17).addBox(-6.6591F, -24.6083F, -0.5F, 1.0F, 33.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3022F, 6.7537F, -1.4201F, -0.0261F, 0.243F, 3.0337F));
		PartDefinition head = partdefinition.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(26, 0).addBox(-2.0F, -3.1F, -3.8333F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(12, 17).addBox(-3.0F, -7.1F, -3.8333F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.7F, -15.8F, 0.2833F));
		PartDefinition cube_r10 = head.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(32, 26).addBox(-1.0F, -5.6742F, -2.92F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.5F, 1.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition leg_l = partdefinition.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(0.8781F, 6.8165F, -0.3316F));
		PartDefinition cube_r11 = leg_l.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(12, 31).addBox(-0.4F, -0.5F, -2.1F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.1219F, 16.6835F, 1.4816F, 0.0F, -0.3665F, 0.0F));
		PartDefinition cube_r12 = leg_l.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(58, 37).addBox(-0.2994F, -0.4328F, 0.8559F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(16, 37).addBox(0.7006F, -0.4328F, 0.2559F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.6165F, 8.2042F, 2.7075F, -0.0029F, -0.0468F, 0.1223F));
		PartDefinition cube_r13 = leg_l.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(58, 23).addBox(-0.5058F, -9.1232F, 0.7519F, 3.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(27, 8).addBox(0.4942F, -9.1232F, 0.2519F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.6165F, 8.2042F, 2.7075F, 0.3408F, 0.1376F, -0.369F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		leg_r.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		torso.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		arm_r.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		arm_l.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg_l.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.leg_r.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
		this.head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.head.xRot = headPitch / (180F / (float) Math.PI);
		this.arm_r.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * limbSwingAmount;
		this.arm_l.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
		this.leg_l.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
	}
}
