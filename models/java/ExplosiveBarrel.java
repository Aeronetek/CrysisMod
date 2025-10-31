// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class ExplosiveBarrel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "explosivebarrel"), "main");
	private final ModelPart ExplosiveBarrel;

	public ExplosiveBarrel(ModelPart root) {
		this.ExplosiveBarrel = root.getChild("ExplosiveBarrel");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ExplosiveBarrel = partdefinition.addOrReplaceChild("ExplosiveBarrel", CubeListBuilder.create().texOffs(36, 0).addBox(-2.0F, -16.0F, -5.0F, 4.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = ExplosiveBarrel.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(35, 38).addBox(-2.1F, -16.0F, -5.0F, 4.2F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r2 = ExplosiveBarrel.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(4, 38).addBox(-2.1F, -16.0F, -5.0F, 4.2F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));

		PartDefinition cube_r3 = ExplosiveBarrel.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 8).addBox(-2.0F, -16.0F, -5.0F, 4.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		ExplosiveBarrel.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}