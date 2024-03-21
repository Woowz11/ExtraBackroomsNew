package woowz.ebrn.client.model;

import net.minecraft.world.entity.Entity;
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
public class Modelphenomenon<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("ebr", "modelphenomenon"), "main");
	public final ModelPart body;
	public final ModelPart head;

	public Modelphenomenon(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 62).addBox(-3.2927F, -11.5782F, -3.2484F, 9.0F, 11.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(92, 19).addBox(-8.2927F, -11.5782F, -0.2484F, 18.0F, 11.0F, 0.0F, new CubeDeformation(0.0F))
						.texOffs(0, 88).addBox(-6.2927F, 3.4218F, -3.7484F, 7.0F, 33.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(88, 67).addBox(-12.2927F, 3.4218F, 0.2516F, 20.0F, 33.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(32, 60)
						.addBox(-1.2927F, -11.5782F, 2.7516F, 4.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(28, 77).addBox(5.7073F, -11.5782F, -2.2484F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(2.2927F, -12.4218F, 0.2484F));
		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(92, 39).addBox(-10.5F, -5.5F, 0.0F, 18.0F, 9.0F, 0.0F, new CubeDeformation(-0.01F)).texOffs(0, 73).addBox(-4.5F, -5.5F, -3.0F, 7.0F, 9.0F, 6.0F, new CubeDeformation(-0.01F)),
				PartPose.offsetAndRotation(-0.4025F, 3.0511F, -0.2484F, 0.0F, 0.0F, 0.3491F));
		PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(7, 32).addBox(-2.5F, -8.5F, 0.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2073F, -6.0782F, -0.2484F, 0.2618F, 0.0F, 0.0F));
		PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 49).addBox(-5.0F, -0.9F, -4.3F, 5.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2073F, -6.0782F, -0.2484F, 0.0F, 0.0F, 0.9163F));
		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(3.0833F, -26.1308F, -0.5545F));
		PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(1, 10).addBox(-2.25F, 0.75F, -2.5F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 19).addBox(-4.25F, -3.25F, -0.5F, 9.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(98, 0)
						.addBox(-7.25F, -8.25F, 0.5F, 15.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-3.25F, -4.25F, -2.5F, 7.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.8333F, -1.4192F, -0.6955F, 0.0873F, 0.0435F, 0.0038F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.head.xRot = headPitch / (180F / (float) Math.PI);
	}
}
