// Made with Blockbench 4.7.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class FlashbangModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "flashbangmodel"), "main");
	private final ModelPart flashbang;

	public FlashbangModel(ModelPart root) {
		this.flashbang = root.getChild("flashbang");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition flashbang = partdefinition.addOrReplaceChild("flashbang", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition bottom = flashbang.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(51, 31).addBox(-6.0F, -4.0F, -2.5F, 12.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 16).addBox(-2.5F, -4.0F, -6.0F, 5.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = bottom.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(22, 36).addBox(-2.4F, -4.0F, -6.0F, 4.8F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r2 = bottom.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 32).addBox(-2.4F, -4.0F, -6.0F, 4.8F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition top = flashbang.addOrReplaceChild("top", CubeListBuilder.create().texOffs(44, 20).addBox(-6.0F, -5.0F, -2.5F, 12.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-2.5F, -5.0F, -6.0F, 5.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -20.0F, 0.0F));

		PartDefinition cube_r3 = top.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(22, 4).addBox(-2.4F, -4.0F, -6.0F, 4.8F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r4 = top.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(22, 20).addBox(-2.4F, -4.0F, -6.0F, 4.8F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition middle = flashbang.addOrReplaceChild("middle", CubeListBuilder.create().texOffs(56, 0).addBox(-4.0F, -19.1F, -1.7F, 8.0F, 17.0F, 3.4F, new CubeDeformation(0.0F))
		.texOffs(22, 52).addBox(-1.7F, -19.0F, -4.0F, 3.4F, 17.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition cube_r5 = middle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(22, 52).addBox(-1.6F, -17.0F, -4.0F, 3.2F, 17.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r6 = middle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(22, 52).addBox(-1.6F, -17.0F, -4.0F, 3.2F, 17.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition pin = flashbang.addOrReplaceChild("pin", CubeListBuilder.create().texOffs(62, 40).addBox(-3.0F, -27.0F, -2.0F, 9.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(66, 65).addBox(6.85F, -24.9F, -2.0F, 1.0F, 17.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(62, 46).addBox(3.85F, -8.9F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(45, 69).addBox(-2.925F, -30.95F, -2.0F, 7.45F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 16).addBox(-5.8F, -30.95F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(22, 0).addBox(-3.8F, -30.45F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r7 = pin.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-1.375F, -4.475F, -1.975F, 2.0F, 4.2F, 3.95F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, -26.5F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r8 = pin.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 22).addBox(-1.0F, 0.2F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -25.5F, 0.0F, 0.0F, 0.0F, 0.4363F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		flashbang.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}