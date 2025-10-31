// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class pistol_Converted<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "pistol_converted"), "main");
	private final ModelPart arm;
	private final ModelPart pistol;
	private final ModelPart head;
	private final ModelPart handle;
	private final ModelPart clip;
	private final ModelPart trigger;

	public pistol_Converted(ModelPart root) {
		this.arm = root.getChild("arm");
		this.pistol = this.arm.getChild("pistol");
		this.head = this.pistol.getChild("head");
		this.handle = this.pistol.getChild("handle");
		this.clip = this.pistol.getChild("clip");
		this.trigger = this.pistol.getChild("trigger");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition arm = partdefinition.addOrReplaceChild("arm", CubeListBuilder.create().texOffs(-25, -22).addBox(-8.0F, -4.0F, -24.0F, 8.0F, 8.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 20.0F, 21.0F));

		PartDefinition pistol = arm.addOrReplaceChild("pistol", CubeListBuilder.create(), PartPose.offset(-4.0F, -4.0F, -22.0F));

		PartDefinition head = pistol.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -15.0F, -7.0F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F))
		.texOffs(36, 38).addBox(-8.75F, -14.0F, 16.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 39).addBox(-7.75F, -14.0F, 16.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 39).addBox(-8.75F, -16.0F, 13.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 39).addBox(-7.75F, -16.0F, 13.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 37).addBox(-8.75F, -15.25F, 13.0F, 1.5F, 0.25F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 35).addBox(-8.5F, -14.0F, -8.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 35).addBox(-9.0F, -10.0F, -2.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 35).addBox(-9.0F, -10.0F, -4.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 35).addBox(-9.0F, -10.0F, -6.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 37).addBox(-9.0F, -10.0F, 0.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 37).addBox(-9.0F, -10.0F, 2.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(18, 40).addBox(-8.1F, -15.5F, -6.0F, 0.25F, 0.5F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 28).addBox(-7.0F, -12.0F, 8.0F, 0.5F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 8.0F, -12.0F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(36, 40).addBox(4.25F, -17.0F, 13.0F, 0.5F, 0.25F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(14, 40).addBox(-16.0F, -5.7F, 13.0F, 0.5F, 0.25F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition handle = pistol.addOrReplaceChild("handle", CubeListBuilder.create(), PartPose.offset(8.0F, 8.0F, -12.0F));

		PartDefinition cube_r3 = handle.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 28).addBox(-8.99F, -6.0F, 12.0F, 1.98F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition clip = pistol.addOrReplaceChild("clip", CubeListBuilder.create(), PartPose.offset(8.0F, 8.0F, 0.0F));

		PartDefinition cube_r4 = clip.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(1, 29).addBox(-8.0F, -6.0F, 12.0F, 1.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 0.0F, -11.5F, 0.3927F, 0.0F, 0.0F));

		PartDefinition trigger = pistol.addOrReplaceChild("trigger", CubeListBuilder.create().texOffs(14, 35).addBox(-9.0F, -10.0F, 4.0F, 2.0F, 4.1F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 28).addBox(-9.0F, -7.0F, 5.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 8.0F, -12.0F));

		PartDefinition cube_r5 = trigger.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(32, 37).addBox(-8.0F, -13.0F, 3.0F, 0.5F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}