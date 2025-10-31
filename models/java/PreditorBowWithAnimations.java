// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class PreditorBowWithAnimations<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "preditorbowwithanimations"), "main");
	private final ModelPart Predator_bow_pulling_0;
	private final ModelPart string;
	private final ModelPart bottom;
	private final ModelPart second_bottom;
	private final ModelPart top;
	private final ModelPart second_top;
	private final ModelPart top_arm;
	private final ModelPart base;
	private final ModelPart bottom_arm;
	private final ModelPart handel;
	private final ModelPart carbon_impact_arrow;

	public PreditorBowWithAnimations(ModelPart root) {
		this.Predator_bow_pulling_0 = root.getChild("Predator_bow_pulling_0");
		this.string = this.Predator_bow_pulling_0.getChild("string");
		this.bottom = this.string.getChild("bottom");
		this.second_bottom = this.bottom.getChild("second_bottom");
		this.top = this.string.getChild("top");
		this.second_top = this.top.getChild("second_top");
		this.top_arm = this.Predator_bow_pulling_0.getChild("top_arm");
		this.base = this.Predator_bow_pulling_0.getChild("base");
		this.bottom_arm = this.Predator_bow_pulling_0.getChild("bottom_arm");
		this.handel = this.Predator_bow_pulling_0.getChild("handel");
		this.carbon_impact_arrow = this.Predator_bow_pulling_0.getChild("carbon_impact_arrow");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Predator_bow_pulling_0 = partdefinition.addOrReplaceChild("Predator_bow_pulling_0", CubeListBuilder.create(), PartPose.offset(-0.25F, 26.0F, -3.25F));

		PartDefinition string = Predator_bow_pulling_0.addOrReplaceChild("string", CubeListBuilder.create(), PartPose.offset(8.0F, 8.0F, -8.0F));

		PartDefinition bottom = string.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(24, 50).addBox(-0.25F, -2.4672F, -0.6788F, 0.5F, 3.0F, 0.5F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -1.0F, 15.0F));

		PartDefinition second_bottom = bottom.addOrReplaceChild("second_bottom", CubeListBuilder.create().texOffs(22, 58).addBox(-0.25F, -12.0F, -0.55F, 0.5F, 12.0F, 0.5F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -0.2F));

		PartDefinition top = string.addOrReplaceChild("top", CubeListBuilder.create().texOffs(24, 50).addBox(-0.25F, -0.5328F, -0.6788F, 0.5F, 3.0F, 0.5F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -30.0F, 15.0F));

		PartDefinition second_top = top.addOrReplaceChild("second_top", CubeListBuilder.create().texOffs(22, 58).addBox(-0.25F, -20.0F, 0.25F, 0.5F, 13.0F, 0.5F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, -1.0F));

		PartDefinition top_arm = Predator_bow_pulling_0.addOrReplaceChild("top_arm", CubeListBuilder.create().texOffs(50, 37).addBox(-9.0F, -31.0F, 4.5F, 2.0F, 1.0F, 8.5F, new CubeDeformation(0.0F))
		.texOffs(58, 60).addBox(-8.75F, -31.9F, 11.1F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(52, 16).addBox(-8.5F, -28.0F, 2.1585F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(58, 60).addBox(-8.75F, -25.0F, 1.5F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 8.0F, -5.0F));

		PartDefinition cube_r1 = top_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(58, 47).addBox(-9.0F, -17.5F, 19.5F, 2.0F, 7.0F, 0.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r2 = top_arm.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(16, 58).addBox(-9.0F, -6.8284F, -1.6508F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.0F, 1.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition base = Predator_bow_pulling_0.addOrReplaceChild("base", CubeListBuilder.create().texOffs(56, 33).addBox(-9.5F, -23.75F, 8.0F, 2.5F, 0.5F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(30, 64).addBox(-11.0F, -21.5F, 8.0F, 0.5F, 2.5F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 37).addBox(-10.75F, -20.0F, 4.0F, 2.5F, 3.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(56, 16).addBox(-8.75F, -16.5F, 6.0F, 0.5F, 2.5F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(42, 16).addBox(-8.75F, -17.0F, 5.0F, 1.5F, 0.5F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(58, 55).addBox(-7.5F, -18.0F, 5.0F, 0.5F, 1.5F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(16, 50).addBox(-8.75F, -14.0F, 10.0F, 1.5F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 10.0F, -8.0F));

		PartDefinition cube_r3 = base.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(30, 64).addBox(-5.5F, -8.5F, 4.0F, 0.5F, 2.75F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, -14.0F, 4.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition bottom_arm = Predator_bow_pulling_0.addOrReplaceChild("bottom_arm", CubeListBuilder.create().texOffs(58, 60).addBox(-0.75F, -3.1F, 10.1F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(26, 37).addBox(-1.0F, -3.0F, 2.0F, 2.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(26, 64).addBox(-0.5F, -8.7696F, 0.1585F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(58, 60).addBox(-0.75F, -10.5F, -0.5F, 1.5F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, -4.0F));

		PartDefinition cube_r4 = bottom_arm.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(58, 8).addBox(-0.5F, -11.0F, -2.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bottom_arm.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(58, 47).addBox(-9.0F, -10.5F, -2.5F, 2.0F, 7.0F, 0.5F, new CubeDeformation(0.0F))
		.texOffs(56, 26).addBox(-9.0F, -4.5F, -2.0F, 2.0F, 1.0F, 5.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -2.0F, -3.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition handel = Predator_bow_pulling_0.addOrReplaceChild("handel", CubeListBuilder.create().texOffs(24, 50).addBox(-0.75F, -15.0F, 5.5F, 0.5F, 3.0F, 0.5F, new CubeDeformation(0.0F))
		.texOffs(30, 64).addBox(-0.25F, -15.0F, 2.0F, 0.5F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(58, 0).addBox(-0.75F, -15.0F, -4.5F, 0.5F, 1.0F, 6.5F, new CubeDeformation(0.0F))
		.texOffs(44, 64).addBox(-0.75F, -16.0F, 3.0F, 0.5F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 11.0F, -5.0F));

		PartDefinition cube_r6 = handel.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(58, 55).addBox(-0.75F, -13.7F, -2.5F, 0.5F, 1.0F, 3.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition carbon_impact_arrow = Predator_bow_pulling_0.addOrReplaceChild("carbon_impact_arrow", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -7.25F, -14.0F, 0.25F, 0.25F, 21.0F, new CubeDeformation(0.0F))
		.texOffs(40, 64).addBox(0.01F, -7.5F, 4.5F, 0.23F, 0.75F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(24, 53).addBox(0.0F, -7.75F, 5.0F, 0.25F, 1.25F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 64).addBox(-0.25F, -7.24F, 4.5F, 0.75F, 0.23F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(42, 20).addBox(-0.5F, -7.25F, 5.0F, 1.25F, 0.25F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(42, 20).addBox(-0.5F, -7.2F, -13.0F, 1.25F, 0.1F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 64).addBox(-0.25F, -7.2F, -13.5F, 0.75F, 0.1F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(40, 64).addBox(0.05F, -7.5F, -13.5F, 0.1F, 0.75F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(24, 55).addBox(0.05F, -7.75F, -13.0F, 0.1F, 1.25F, 0.5F, new CubeDeformation(0.0F))
		.texOffs(24, 55).addBox(0.05F, -8.0F, -12.5F, 0.1F, 1.75F, 0.5F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-0.75F, -7.2F, -12.5F, 1.75F, 0.1F, 0.25F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r7 = carbon_impact_arrow.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(64, 47).addBox(-1.25F, -1.5F, -1.25F, 1.5F, 1.5F, 0.25F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -7.0F, -11.0F, 0.0F, 0.0F, -0.7854F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Predator_bow_pulling_0.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}