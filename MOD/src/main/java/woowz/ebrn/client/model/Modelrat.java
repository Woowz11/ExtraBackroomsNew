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
public class Modelrat<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("ebr", "modelrat"), "main");
	public final ModelPart body;
	public final ModelPart head;
	public final ModelPart legs_front;
	public final ModelPart legs_back;
	public final ModelPart hvost;

	public Modelrat(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.legs_front = root.getChild("legs_front");
		this.legs_back = root.getChild("legs_back");
		this.hvost = root.getChild("hvost");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.3F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F)).texOffs(9, 10).addBox(-0.5F, -2.1F, -2.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(8, 0).addBox(-0.5F, -0.6F, -2.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F)).texOffs(0, 0)
				.addBox(-1.5F, -1.6F, -0.1F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(0.5F, -1.6F, -0.1F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.4F, -2.2F));
		PartDefinition legs_front = partdefinition.addOrReplaceChild("legs_front", CubeListBuilder.create().texOffs(0, 12).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.101F)), PartPose.offset(0.0F, 23.6F, -1.5F));
		PartDefinition legs_back = partdefinition.addOrReplaceChild("legs_back", CubeListBuilder.create().texOffs(0, 12).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.101F)), PartPose.offset(0.0F, 23.6F, 1.5F));
		PartDefinition hvost = partdefinition.addOrReplaceChild("hvost", CubeListBuilder.create().texOffs(1, 7).addBox(-0.5F, -0.5133F, -0.1722F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)),
				PartPose.offsetAndRotation(0.0F, 22.5F, 1.7F, -0.48F, 0.0F, 0.0F));
		PartDefinition hvost_end = hvost.addOrReplaceChild("hvost_end", CubeListBuilder.create().texOffs(6, 6).addBox(-0.5F, -0.5066F, -0.5442F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)),
				PartPose.offsetAndRotation(0.0F, -0.0441F, 2.8082F, 0.4363F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		legs_front.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		legs_back.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hvost.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.head.xRot = headPitch / (180F / (float) Math.PI);
		this.hvost.yRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
		this.legs_back.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
		this.legs_front.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
	}
}
