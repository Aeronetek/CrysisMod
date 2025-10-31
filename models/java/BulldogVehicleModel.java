// Made with Blockbench 4.7.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class BulldogVehicleModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "bulldogvehiclemodel"), "main");
	private final ModelPart bulldog;

	public BulldogVehicleModel(ModelPart root) {
		this.bulldog = root.getChild("bulldog");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bulldog = partdefinition.addOrReplaceChild("bulldog", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition front = bulldog.addOrReplaceChild("front", CubeListBuilder.create().texOffs(53, 30).addBox(-10.0F, -8.8F, -21.2F, 17.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(23, 55).addBox(-7.0F, -4.8F, -21.2F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(84, 19).addBox(-9.0F, -5.8F, -21.2F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 44).addBox(-8.5F, -8.8F, -20.2F, 15.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(52, 46).addBox(-7.0F, -6.8F, -20.2F, 11.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(69, 68).addBox(-6.0F, -4.8F, -18.2F, 9.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(72, 81).addBox(4.0F, -8.8F, -20.2F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(81, 30).addBox(-8.0F, -8.8F, -20.2F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.1F, 0.6F));

		PartDefinition cube_r1 = front.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(44, 21).addBox(-9.0F, -0.7F, -7.2F, 16.0F, 1.0F, 6.6F, new CubeDeformation(0.0F))
		.texOffs(72, 0).addBox(-8.0F, 0.3F, -5.2F, 15.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 71).addBox(-8.0F, 0.3F, -7.2F, 15.0F, 2.0F, 3.6F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, -10.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r2 = front.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(35, 67).addBox(-10.0F, 0.3F, -9.2F, 17.0F, 4.0F, 2.6F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, -9.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r3 = front.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 33).addBox(-8.0F, -0.7F, -9.8F, 15.0F, 1.0F, 9.2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, -9.0F, -1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r4 = front.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 21).addBox(-9.0F, -0.3474F, 0.6601F, 17.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -8.3F, -21.7F, 0.2182F, 0.0F, 0.0F));

		PartDefinition base = bulldog.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -5.0F, -10.0F, 16.0F, 1.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(15, 101).addBox(6.0F, -18.0F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(63, 78).addBox(-9.0F, -18.0F, 0.0F, 16.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(63, 81).addBox(-4.0F, -18.0F, 1.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 59).addBox(-4.0F, -18.0F, 9.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(35, 94).addBox(2.0F, -18.0F, 3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(23, 60).addBox(-6.0F, -18.0F, 3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(22, 82).addBox(-10.0F, -18.0F, 0.0F, 1.0F, 15.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 12).addBox(-10.0F, -18.0F, 10.05F, 17.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 0).addBox(-2.0F, -14.0F, 11.05F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 46).addBox(6.0F, -18.0F, -6.6F, 1.0F, 1.1F, 17.1F, new CubeDeformation(0.0F))
		.texOffs(52, 0).addBox(-10.0F, -18.0F, -6.6F, 1.0F, 1.1F, 17.1F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r5 = base.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(44, 21).addBox(-0.5F, -4.45F, -0.4F, 1.0F, 4.275F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -13.5F, 11.5F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r6 = base.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 44).addBox(6.5F, -6.5F, 0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 33).addBox(-9.5F, -6.5F, 0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(84, 22).addBox(-8.5F, -6.5F, 0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 46).addBox(-1.5F, -6.5F, 0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -12.5F, -10.5F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r7 = base.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(40, 46).addBox(3.4F, -0.5F, 4.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 49).addBox(3.4F, -0.5F, -4.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -17.5F, 1.5F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r8 = base.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(60, 12).addBox(-2.3F, -0.5F, 8.9F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(39, 58).addBox(-2.1F, -0.5F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -17.5F, 1.5F, 0.0F, 0.7854F, 0.0F));

		PartDefinition front_left_chair = base.addOrReplaceChild("front_left_chair", CubeListBuilder.create().texOffs(91, 90).addBox(-3.0F, -2.1F, -5.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -4.0F, -3.5F));

		PartDefinition cube_r9 = front_left_chair.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 101).addBox(-3.0F, -10.0F, -0.5F, 6.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition back_left_chair = base.addOrReplaceChild("back_left_chair", CubeListBuilder.create().texOffs(54, 93).addBox(-2.0F, -2.1F, -5.5F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -4.0F, 8.5F));

		PartDefinition cube_r10 = back_left_chair.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(102, 67).addBox(-2.0F, -10.0F, -0.5F, 5.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition back_right_chair = base.addOrReplaceChild("back_right_chair", CubeListBuilder.create().texOffs(93, 49).addBox(-2.0F, -2.1F, -5.5F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -4.0F, 8.5F));

		PartDefinition cube_r11 = back_right_chair.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(64, 102).addBox(-2.0F, -10.0F, -0.5F, 5.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition front_right_chair = base.addOrReplaceChild("front_right_chair", CubeListBuilder.create().texOffs(88, 81).addBox(-3.0F, -2.1F, -5.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, -4.0F, -3.5F));

		PartDefinition cube_r12 = front_right_chair.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(94, 99).addBox(-3.0F, -10.0F, -0.5F, 6.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition spare_tire = base.addOrReplaceChild("spare_tire", CubeListBuilder.create().texOffs(56, 111).addBox(-0.55F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(46, 118).addBox(-1.1F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(118, 42).addBox(-1.1F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.75F, 22.3F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r13 = spare_tire.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(117, 19).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(118, 5).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(106, 108).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r14 = spare_tire.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(118, 47).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(82, 118).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(95, 111).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r15 = spare_tire.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(118, 96).addBox(-1.1F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(101, 118).addBox(-1.1F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(112, 9).addBox(-0.55F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition front_left_door = bulldog.addOrReplaceChild("front_left_door", CubeListBuilder.create().texOffs(51, 75).addBox(0.0F, -2.9F, -0.5F, 1.0F, 8.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(25, 94).addBox(0.0F, -8.9F, 2.0F, 1.0F, 1.0F, 6.7F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -9.1F, -8.5F));

		PartDefinition cube_r16 = front_left_door.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 33).addBox(-0.5F, -6.4886F, -0.8615F, 1.0F, 6.5F, 1.1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.5896F, 0.2048F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r17 = front_left_door.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(18, 123).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.9F, 8.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition front_right_door = bulldog.addOrReplaceChild("front_right_door", CubeListBuilder.create().texOffs(30, 75).addBox(-1.0F, -2.9F, -0.5F, 1.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(42, 75).addBox(-1.0F, -8.9F, 2.0F, 1.0F, 1.0F, 6.7F, new CubeDeformation(0.0F)), PartPose.offset(-9.0F, -9.1F, -8.5F));

		PartDefinition cube_r18 = front_right_door.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 21).addBox(-0.5F, -6.4886F, -0.8615F, 1.0F, 6.5F, 1.1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -2.5896F, 0.2048F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r19 = front_right_door.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(107, 79).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -2.9F, 8.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition back_left_door = bulldog.addOrReplaceChild("back_left_door", CubeListBuilder.create().texOffs(0, 82).addBox(0.0F, -3.0F, -0.2F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(11, 0).addBox(0.0F, -3.0F, 7.8F, 1.0F, 2.5F, 2.3F, new CubeDeformation(0.0F))
		.texOffs(106, 38).addBox(0.0F, -9.0F, 0.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(41, 93).addBox(0.0F, -9.0F, 0.0F, 1.0F, 1.1F, 9.5F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -9.0F, 1.0F));

		PartDefinition cube_r20 = back_left_door.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(95, 67).addBox(-1.0F, -6.0F, -1.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -3.0F, 10.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r21 = back_left_door.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(97, 28).addBox(-0.5F, -1.4F, -1.8F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.3079F, 8.5081F, -0.3927F, 0.0F, 0.0F));

		PartDefinition back_right_door = bulldog.addOrReplaceChild("back_right_door", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -3.0F, -0.2F, 1.0F, 9.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(0.0F, -3.0F, 7.8F, 1.0F, 3.5F, 2.3F, new CubeDeformation(0.0F))
		.texOffs(0, 82).addBox(0.0F, -9.0F, 0.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(9, 89).addBox(0.0F, -9.0F, 0.0F, 1.0F, 1.1F, 9.5F, new CubeDeformation(0.0F)), PartPose.offset(-10.0F, -9.0F, 1.0F));

		PartDefinition cube_r22 = back_right_door.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(76, 81).addBox(-1.0F, -6.0F, -1.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -3.0F, 10.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r23 = back_right_door.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 55).addBox(-0.5F, -1.4F, -1.8F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3079F, 8.5081F, -0.3927F, 0.0F, 0.0F));

		PartDefinition back = bulldog.addOrReplaceChild("back", CubeListBuilder.create().texOffs(40, 35).addBox(-9.0F, -5.3F, 21.0F, 15.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(0, 55).addBox(-4.0F, -7.3F, 13.0F, 5.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(0, 78).addBox(-9.0F, -4.6716F, 29.0574F, 15.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(72, 5).addBox(-9.0F, -9.6716F, 30.0574F, 15.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 0).addBox(-10.0F, -9.3716F, 21.0574F, 1.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(65, 114).addBox(-10.0F, -9.3716F, 28.0574F, 1.0F, 5.7F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(77, 93).addBox(6.0F, -9.3716F, 21.0574F, 1.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(9, 115).addBox(6.0F, -9.3716F, 28.0574F, 1.0F, 5.7F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.5F, -10.0F));

		PartDefinition cube_r24 = back.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(64, 60).addBox(-9.0F, -17.4F, -13.9F, 15.0F, 1.0F, 5.3F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.0071F, 0.0F, 0.0F));

		PartDefinition front_wheels = bulldog.addOrReplaceChild("front_wheels", CubeListBuilder.create().texOffs(84, 46).addBox(-7.0F, -0.5F, -0.5F, 14.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -3.85F, -15.4F));

		PartDefinition front_left_wheel = front_wheels.addOrReplaceChild("front_left_wheel", CubeListBuilder.create().texOffs(77, 105).addBox(-0.55F, -1.65F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(74, 115).addBox(-1.1F, -2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(115, 65).addBox(-1.1F, 3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, -1.0F, -0.1F));

		PartDefinition cube_r25 = front_left_wheel.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(38, 115).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(115, 109).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(106, 28).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r26 = front_left_wheel.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(115, 30).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(115, 70).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(106, 2).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r27 = front_left_wheel.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(112, 25).addBox(-1.1F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(112, 115).addBox(-1.1F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(86, 108).addBox(-0.55F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition front_right_wheel = front_wheels.addOrReplaceChild("front_right_wheel", CubeListBuilder.create().texOffs(29, 103).addBox(-0.55F, -1.65F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(84, 49).addBox(-1.1F, -2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(11, 82).addBox(-1.1F, 3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -1.0F, -0.1F));

		PartDefinition cube_r28 = front_right_wheel.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(52, 12).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(31, 58).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(20, 103).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r29 = front_right_wheel.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(71, 93).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(100, 58).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(38, 105).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r30 = front_right_wheel.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(110, 49).addBox(-1.1F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(112, 0).addBox(-1.1F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(47, 105).addBox(-0.55F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition back_wheels = bulldog.addOrReplaceChild("back_wheels", CubeListBuilder.create().texOffs(84, 25).addBox(-7.0F, -0.5F, -0.5F, 14.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -3.85F, 14.6F));

		PartDefinition back_left_wheel = back_wheels.addOrReplaceChild("back_left_wheel", CubeListBuilder.create().texOffs(29, 113).addBox(-0.55F, -1.65F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(121, 101).addBox(-1.1F, -2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(90, 121).addBox(-1.1F, 3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, -1.0F, -0.1F));

		PartDefinition cube_r31 = back_left_wheel.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(54, 121).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(121, 75).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(20, 113).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r32 = back_left_wheel.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(122, 57).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(122, 88).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(113, 55).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r33 = back_left_wheel.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(117, 122).addBox(-1.1F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(0, 123).addBox(-1.1F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(113, 86).addBox(-0.55F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition back_right_wheel = back_wheels.addOrReplaceChild("back_right_wheel", CubeListBuilder.create().texOffs(112, 76).addBox(-0.55F, -1.65F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(74, 120).addBox(-1.1F, -2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(35, 120).addBox(-1.1F, 3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -1.0F, -0.1F));

		PartDefinition cube_r34 = back_right_wheel.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(119, 52).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(119, 83).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(112, 35).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r35 = back_right_wheel.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(109, 120).addBox(-1.65F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(120, 117).addBox(-1.65F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(112, 99).addBox(-1.1F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.55F, 1.1F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r36 = back_right_wheel.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(121, 10).addBox(-1.1F, 2.75F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(121, 35).addBox(-1.1F, -3.85F, -1.54F, 2.2F, 1.1F, 3.08F, new CubeDeformation(0.0F))
		.texOffs(0, 113).addBox(-0.55F, -2.75F, -1.54F, 1.1F, 5.5F, 3.08F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 1.5708F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bulldog.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}