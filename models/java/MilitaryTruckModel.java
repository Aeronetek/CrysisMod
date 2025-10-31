// Made with Blockbench 4.7.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class MilitaryTruckModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "militarytruckmodel"), "main");
	private final ModelPart military_truck;

	public MilitaryTruckModel(ModelPart root) {
		this.military_truck = root.getChild("military_truck");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition military_truck = partdefinition.addOrReplaceChild("military_truck", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = military_truck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -4.0F, -24.0F, 16.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-8.0F, -11.0F, -23.6F, 16.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(53, 29).addBox(-8.0F, -17.4F, -22.5F, 16.0F, 1.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(54, 74).addBox(-8.0F, -6.4F, -22.4F, 16.0F, 2.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(53, 49).addBox(-6.0F, -7.4F, -20.4F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(53, 43).addBox(1.0F, -7.4F, -20.4F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 24).addBox(-7.0F, -10.4F, -11.4F, 14.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 30).addBox(-7.0F, -17.4F, -11.4F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 0).addBox(5.0F, -14.4F, -11.4F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 12).addBox(-7.0F, -14.4F, -11.4F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 70).addBox(7.0F, -17.4F, -14.4F, 1.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 70).addBox(-8.0F, -17.4F, -14.4F, 1.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.6F, 0.0F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(36, 100).addBox(4.5F, -3.5F, -0.5F, 5.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(-2.5F, -3.5F, -0.5F, 5.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -9.9F, -15.9F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(30, 24).addBox(-14.975F, -4.1F, -0.3F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(13, 43).addBox(-0.025F, -4.1F, -0.3F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(80, 0).addBox(-14.675F, -2.1F, -0.3F, 15.35F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -1.5F, -19.0F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(36, 6).addBox(-16.0F, -5.9F, -0.6F, 1.0F, 6.0F, 1.4F, new CubeDeformation(0.0F))
		.texOffs(36, 13).addBox(-1.0F, -5.9F, -0.6F, 1.0F, 6.0F, 1.4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -11.0F, -23.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(53, 29).addBox(3.0F, -3.5F, 1.4F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 6).addBox(-8.0F, -3.5F, -1.0F, 16.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.5F, -21.6F, 0.2618F, 0.0F, 0.0F));

		PartDefinition left_door = head.addOrReplaceChild("left_door", CubeListBuilder.create().texOffs(21, 43).addBox(0.0F, -3.9F, 6.8F, 1.0F, 4.0F, 0.8F, new CubeDeformation(0.0F))
		.texOffs(53, 12).addBox(0.0F, 0.1F, 0.8F, 1.0F, 5.0F, 6.8F, new CubeDeformation(0.0F))
		.texOffs(53, 55).addBox(0.0F, -4.9F, 0.8F, 1.0F, 1.0F, 6.8F, new CubeDeformation(0.0F)), PartPose.offset(7.2F, -11.5F, -22.0F));

		PartDefinition cube_r5 = left_door.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 43).addBox(-0.5F, -2.4F, -1.1F, 1.0F, 5.2F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.3761F, 1.2817F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r6 = left_door.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 53).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 2.1F, 0.6F, 0.1745F, 0.0F, 0.0F));

		PartDefinition right_door = head.addOrReplaceChild("right_door", CubeListBuilder.create().texOffs(36, 20).addBox(0.0F, -3.9F, 6.8F, 1.0F, 4.0F, 0.8F, new CubeDeformation(0.0F))
		.texOffs(53, 0).addBox(0.0F, 0.1F, 0.8F, 1.0F, 5.0F, 6.8F, new CubeDeformation(0.0F))
		.texOffs(25, 33).addBox(0.0F, -4.9F, 0.8F, 1.0F, 1.0F, 6.8F, new CubeDeformation(0.0F)), PartPose.offset(-8.2F, -11.5F, -22.0F));

		PartDefinition cube_r7 = right_door.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(34, 30).addBox(-0.5F, -2.4F, -1.1F, 1.0F, 5.2F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.3761F, 1.2817F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r8 = right_door.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(18, 51).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 2.1F, 0.6F, 0.1745F, 0.0F, 0.0F));

		PartDefinition back = military_truck.addOrReplaceChild("back", CubeListBuilder.create().texOffs(53, 0).addBox(6.0F, -8.0F, 10.0F, 1.0F, 4.0F, 25.0F, new CubeDeformation(0.0F))
		.texOffs(80, 6).addBox(-6.0F, -8.0F, 10.0F, 12.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 45).addBox(-7.0F, -8.0F, 10.0F, 1.0F, 4.0F, 25.0F, new CubeDeformation(0.0F))
		.texOffs(20, 48).addBox(-7.0F, -10.0F, 10.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 70).addBox(-7.0F, -11.0F, 10.0F, 1.0F, 1.0F, 25.0F, new CubeDeformation(0.0F))
		.texOffs(36, 0).addBox(-7.0F, -10.0F, 22.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 37).addBox(-7.0F, -10.0F, 16.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(-7.0F, -4.0F, 10.0F, 14.0F, 2.0F, 25.0F, new CubeDeformation(0.0F))
		.texOffs(30, 30).addBox(-7.0F, -10.0F, 28.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-7.0F, -10.0F, 34.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(13, 53).addBox(6.0F, -10.0F, 34.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 33).addBox(6.0F, -10.0F, 28.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 36).addBox(6.0F, -10.0F, 22.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 43).addBox(6.0F, -10.0F, 16.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 49).addBox(6.0F, -10.0F, 10.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(27, 74).addBox(6.0F, -11.0F, 10.0F, 1.0F, 1.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, -13.0F));

		PartDefinition bottom = military_truck.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, -7.0F, 6.0F, 2.0F, 41.0F, new CubeDeformation(0.0F))
		.texOffs(0, 53).addBox(3.0F, -3.0F, 2.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(-6.0F, -3.0F, 2.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, -12.0F));

		PartDefinition front_wheeles = military_truck.addOrReplaceChild("front_wheeles", CubeListBuilder.create().texOffs(0, 38).addBox(-7.1F, -0.4F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 86).addBox(-2.1F, -2.4F, -1.5F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 96).addBox(-7.1F, -3.4F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 96).addBox(5.9F, -3.4F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.4F, -3.6F, -15.5F));

		PartDefinition cube_r9 = front_wheeles.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(98, 51).addBox(1.5003F, -3.5F, -1.5F, 2.9997F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(98, 51).addBox(-11.4997F, -3.5F, -1.5F, 2.9997F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, 0.1F, 0.0F, 2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r10 = front_wheeles.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(96, 29).addBox(-2.4998F, -3.5F, -1.5F, 2.9998F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(96, 29).addBox(-15.4998F, -3.5F, -1.5F, 2.9998F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4F, 0.1F, 0.0F, -2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r11 = front_wheeles.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(12, 96).addBox(-2.5F, -3.5F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(12, 96).addBox(-15.5F, -3.5F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4F, 0.1F, 0.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition middle_wheeles = military_truck.addOrReplaceChild("middle_wheeles", CubeListBuilder.create().texOffs(0, 38).addBox(-7.1F, -0.4F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 86).addBox(-2.1F, -2.4F, -1.5F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 96).addBox(-7.1F, -3.4F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 96).addBox(5.9F, -3.4F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.4F, -3.6F, 1.5F));

		PartDefinition cube_r12 = middle_wheeles.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(98, 51).addBox(1.5003F, -3.5F, -1.5F, 2.9997F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(98, 51).addBox(-11.4997F, -3.5F, -1.5F, 2.9997F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, 0.1F, 0.0F, 2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r13 = middle_wheeles.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(96, 29).addBox(-2.4998F, -3.5F, -1.5F, 2.9998F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(96, 29).addBox(-15.4998F, -3.5F, -1.5F, 2.9998F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4F, 0.1F, 0.0F, -2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r14 = middle_wheeles.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(12, 96).addBox(-2.5F, -3.5F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(12, 96).addBox(-15.5F, -3.5F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4F, 0.1F, 0.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition back_wheeles = military_truck.addOrReplaceChild("back_wheeles", CubeListBuilder.create().texOffs(0, 38).addBox(-7.1F, -0.4F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 86).addBox(-2.1F, -2.4F, -1.5F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 96).addBox(-7.1F, -3.4F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 96).addBox(5.9F, -3.4F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.4F, -3.6F, 17.5F));

		PartDefinition cube_r15 = back_wheeles.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(98, 51).addBox(1.5003F, -3.5F, -1.5F, 2.9997F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(98, 51).addBox(-11.4997F, -3.5F, -1.5F, 2.9997F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, 0.1F, 0.0F, 2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r16 = back_wheeles.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(96, 29).addBox(-2.4998F, -3.5F, -1.5F, 2.9998F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(96, 29).addBox(-15.4998F, -3.5F, -1.5F, 2.9998F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4F, 0.1F, 0.0F, -2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r17 = back_wheeles.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(12, 96).addBox(-2.5F, -3.5F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(12, 96).addBox(-15.5F, -3.5F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4F, 0.1F, 0.0F, -1.5708F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		military_truck.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}