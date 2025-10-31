// Made with Blockbench 4.7.1
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class c4<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "c4"), "main");
	private final ModelPart c4;

	public c4(ModelPart root) {
		this.c4 = root.getChild("c4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition c4 = partdefinition.addOrReplaceChild("c4", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition explosives = c4.addOrReplaceChild("explosives", CubeListBuilder.create().texOffs(0, 24).addBox(-36.0F, -8.0F, -4.0F, 72.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(0, 24).addBox(-36.0F, -16.8F, -4.0F, 72.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(0, 24).addBox(-36.0F, -25.6F, -4.0F, 72.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition straps = c4.addOrReplaceChild("straps", CubeListBuilder.create().texOffs(70, 72).addBox(12.0F, -27.2F, -4.4F, 16.0F, 28.0F, 12.8F, new CubeDeformation(0.0F))
		.texOffs(70, 72).addBox(-28.0F, -27.2F, -4.4F, 16.0F, 28.0F, 12.8F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition controller = c4.addOrReplaceChild("controller", CubeListBuilder.create().texOffs(144, 104).addBox(-12.0F, -26.8F, -7.2F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(2, 2).addBox(-11.2F, -29.2F, -6.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(10, 0).addBox(-10.7F, -37.2F, -5.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 0).addBox(-10.7F, -37.2F, -5.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 0).addBox(-2.6F, -37.2F, 4.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 0).addBox(8.3F, -33.2F, 4.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = controller.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(10, 0).addBox(-10.5F, -0.5F, -0.5F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.8F, -32.7F, 5.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r2 = controller.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(10, 0).addBox(-0.4F, -0.5F, -4.5F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2F, -36.7F, -5.0F, 0.0F, -1.5708F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		c4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}