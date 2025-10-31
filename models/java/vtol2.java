// Made with Blockbench 4.9.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class vtol2<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "vtol2"), "main");
	private final ModelPart vtol;

	public vtol2(ModelPart root) {
		this.vtol = root.getChild("vtol");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition vtol = partdefinition.addOrReplaceChild("vtol", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = vtol.addOrReplaceChild("head", CubeListBuilder.create().texOffs(31, 0).addBox(-0.475F, 4.9569F, -2.352F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(62, 62).addBox(-1.475F, 10.9569F, -3.352F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(18, 116).addBox(-2.975F, 2.233F, -13.9298F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(3.025F, 5.233F, -10.9298F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-3.975F, 5.233F, -10.9298F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(10, 112).addBox(-3.975F, 6.233F, -10.8298F, 1.0F, 1.0F, 5.9F, new CubeDeformation(0.0F))
		.texOffs(42, 103).addBox(3.025F, 6.233F, -10.8298F, 1.0F, 1.0F, 5.9F, new CubeDeformation(0.0F))
		.texOffs(107, 112).addBox(-2.975F, -1.5779F, 5.9517F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.025F, -11.8758F, -12.9582F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(52, 82).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0762F, -2.3507F, 7.9517F, 0.0F, 0.0F, 1.309F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(113, 71).addBox(-4.0F, 1.5F, -4.0F, 8.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(42, 95).addBox(-4.0F, 1.5F, -2.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(56, 25).addBox(-4.0F, -0.5F, -6.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.025F, -2.6429F, 10.0193F, -1.9635F, 0.0F, 0.0F));

		PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(123, 109).addBox(-4.0F, -3.0507F, -3.9386F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.025F, -0.5735F, 5.8968F, -0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(52, 68).addBox(-3.0F, -1.4F, -2.1F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.025F, 1.6611F, -11.4704F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r5 = head.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(92, 31).addBox(3.0F, 2.2F, -12.0F, 1.0F, 2.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(118, 95).addBox(3.0F, 0.6F, 4.0F, 3.0F, 5.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(70, 124).addBox(-6.0F, 0.6F, 4.0F, 3.0F, 5.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(83, 101).addBox(-7.0F, 4.6F, 4.0F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(89, 7).addBox(-3.0F, -1.8F, 11.0F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(103, 81).addBox(-3.0F, 4.2F, -2.0F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(21, 95).addBox(-4.0F, 2.2F, -12.0F, 1.0F, 2.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(128, 71).addBox(-3.0F, -1.8F, -3.0F, 6.0F, 7.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(84, 111).addBox(-3.0F, 3.8F, -13.0F, 6.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.025F, -5.8431F, -1.352F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r6 = head.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(87, 71).addBox(-2.0F, 8.3F, -6.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(62, 95).addBox(1.0F, 8.3F, -6.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(108, 88).addBox(-0.5F, 8.8F, -6.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(9, 101).addBox(-1.0F, 7.5F, -6.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.025F, -5.8431F, -4.352F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r7 = head.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(141, 66).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1765F, -2.3507F, 7.9517F, 0.0F, 0.0F, -1.309F));

		PartDefinition DoorToCockPitTop = head.addOrReplaceChild("DoorToCockPitTop", CubeListBuilder.create(), PartPose.offset(0.025F, -8.9854F, -0.0791F));

		PartDefinition cube_r8 = DoorToCockPitTop.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(18, 21).addBox(8.1012F, -9.9924F, -2.6037F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(2.1012F, -9.9924F, -2.6037F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(47, 8).addBox(2.1012F, -9.9924F, -2.6037F, 6.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1012F, 6.6346F, 8.0308F, 0.6109F, 0.0F, 0.0F));

		PartDefinition DoorToCockPitBottom = head.addOrReplaceChild("DoorToCockPitBottom", CubeListBuilder.create(), PartPose.offset(0.025F, 0.3943F, -10.8722F));

		PartDefinition cube_r9 = DoorToCockPitBottom.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(47, 47).addBox(2.1012F, -9.3924F, -16.6037F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(47, 42).addBox(8.1012F, -9.3924F, -16.6037F, 0.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(2, 42).addBox(2.1012F, -9.3924F, -16.5037F, 6.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1012F, -2.745F, 18.8239F, 0.6109F, 0.0F, 0.0F));

		PartDefinition Gun = vtol.addOrReplaceChild("Gun", CubeListBuilder.create().texOffs(128, 120).addBox(-1.0F, -0.5F, -6.8F, 2.0F, 4.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(80, 26).addBox(-0.5F, 1.0F, -11.8F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(64, 82).addBox(-0.5F, 2.0F, -8.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.1428F, -21.088F));

		PartDefinition body = vtol.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(0.2526F, -14.7024F, -10.2402F, 10.0F, 6.0F, 36.0F, new CubeDeformation(0.0F))
		.texOffs(90, 7).addBox(-2.4485F, -2.9451F, 8.47F, 1.0F, 6.0F, 18.0F, new CubeDeformation(0.0F))
		.texOffs(0, 87).addBox(11.5015F, -3.0951F, 7.47F, 1.0F, 6.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(0, 112).addBox(10.4015F, -9.0951F, 1.27F, 1.0F, 17.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 42).addBox(-1.2985F, -9.0951F, 1.27F, 1.0F, 17.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 42).addBox(-1.2474F, 7.9165F, 1.47F, 12.0F, 1.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.2526F, -11.9165F, 5.53F));

		PartDefinition cube_r10 = body.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(73, 82).addBox(-11.6561F, -3.0631F, -5.5F, 6.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1424F, -2.982F, 13.97F, 0.0F, 0.0F, -1.7453F));

		PartDefinition cube_r11 = body.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 68).addBox(-6.6615F, 1.2325F, -5.5F, 7.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1424F, -2.982F, 13.97F, 0.0F, 0.0F, 1.7453F));

		PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(89, 0).addBox(-5.0F, -3.1F, 0.5F, 10.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2526F, -7.2024F, 25.2598F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r13 = body.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(31, 68).addBox(5.5F, -8.2071F, -18.6924F, 1.0F, 7.8F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(52, 82).addBox(-5.5F, -8.2071F, -18.6924F, 1.0F, 7.9F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(47, 42).addBox(-6.5F, -1.2071F, -18.6924F, 13.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7526F, 8.3699F, 1.6706F, -1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r14 = body.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(56, 0).addBox(-5.3F, 0.9F, -6.5F, 7.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1985F, -4.7365F, 13.97F, 0.0F, 0.0F, 1.3963F));

		PartDefinition cube_r15 = body.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(53, 62).addBox(-3.0F, 0.3F, -6.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.5211F, 5.7186F, 13.97F, 0.0F, 0.0F, -1.3963F));

		PartDefinition cube_r16 = body.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(21, 87).addBox(-0.4F, -8.5F, 0.4F, 3.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7526F, -1.5835F, 25.97F, -0.1806F, 0.2577F, -0.0465F));

		PartDefinition cube_r17 = body.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(38, 129).addBox(-9.8F, -8.5F, 2.2F, 3.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7526F, -1.5835F, 25.97F, -0.1806F, -0.2577F, 0.0465F));

		PartDefinition left_wing_mount = body.addOrReplaceChild("left_wing_mount", CubeListBuilder.create().texOffs(110, 0).addBox(11.2526F, -9.0835F, -2.53F, 6.0F, 4.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(50, 109).addBox(17.2526F, -9.0835F, -2.53F, 6.0F, 4.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(128, 84).addBox(17.2526F, -5.5835F, -0.03F, 6.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r18 = left_wing_mount.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(141, 119).addBox(-2.5F, 2.6F, -0.8F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(142, 103).addBox(-2.5F, 0.0F, -1.6F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.7526F, -8.0835F, -3.53F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r19 = left_wing_mount.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(133, 0).addBox(-2.5F, -1.0282F, -4.3079F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.7526F, -7.9803F, 8.6779F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r20 = left_wing_mount.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(133, 98).addBox(-3.4F, -1.0F, -1.0F, 7.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.7526F, -8.0835F, -3.53F, 0.0F, -0.5672F, 0.0F));

		PartDefinition right_wing_mount = body.addOrReplaceChild("right_wing_mount", CubeListBuilder.create().texOffs(0, 15).addBox(19.2526F, -9.0835F, -2.53F, 6.0F, 4.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(13.2526F, -9.0835F, -2.53F, 6.0F, 4.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(85, 124).addBox(13.2526F, -5.5835F, -0.03F, 6.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(-26.0F, 0.0F, 0.0F));

		PartDefinition cube_r21 = right_wing_mount.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(110, 15).addBox(-3.5F, 2.6F, -0.8F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(142, 47).addBox(-3.5F, 0.0F, -1.6F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.7526F, -8.0835F, -3.53F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r22 = right_wing_mount.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(73, 111).addBox(-3.5F, -1.0282F, -4.3079F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.7526F, -7.9803F, 8.6779F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r23 = right_wing_mount.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(92, 52).addBox(-2.5253F, -1.0F, -0.9285F, 7.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.878F, -8.0835F, -2.9015F, 0.0F, 0.5672F, 0.0F));

		PartDefinition door = body.addOrReplaceChild("door", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, 8.0F, 27.0F, 1.6144F, 0.0F, 0.0F));

		PartDefinition cube_r24 = door.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(128, 15).addBox(-4.8F, -14.2164F, -0.2237F, 10.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, -1.789F, 0.0F, 0.0F));

		PartDefinition chairs = body.addOrReplaceChild("chairs", CubeListBuilder.create().texOffs(54, 144).addBox(-1.2F, 0.0F, 43.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(141, 125).addBox(-0.2F, 6.0F, 43.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(54, 144).addBox(9.8F, 0.0F, 43.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(141, 125).mirror().addBox(6.8F, 6.0F, 43.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(141, 125).mirror().addBox(6.8F, 6.0F, 38.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(54, 144).addBox(9.8F, 0.0F, 38.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(141, 125).mirror().addBox(6.8F, 6.0F, 33.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(54, 144).addBox(9.8F, 0.0F, 33.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(141, 125).mirror().addBox(6.8F, 6.0F, 28.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(54, 144).addBox(9.8F, 0.0F, 28.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(54, 144).addBox(-1.2F, 0.0F, 38.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(141, 125).addBox(-0.2F, 6.0F, 38.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(54, 144).addBox(-1.2F, 0.0F, 33.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(141, 125).addBox(-0.2F, 6.0F, 33.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(54, 144).addBox(-1.2F, 0.0F, 28.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(141, 125).addBox(-0.2F, 6.0F, 28.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(90, 62).addBox(9.0F, 0.1F, 31.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(90, 62).addBox(9.0F, 0.1F, 36.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(90, 62).addBox(9.0F, 0.1F, 41.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(90, 62).addBox(-0.2F, 0.1F, 41.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(90, 62).addBox(-0.2F, 0.1F, 36.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(90, 62).addBox(-0.2F, 0.1F, 31.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.0F, -22.0F));

		PartDefinition left_wing = vtol.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(113, 52).addBox(0.0F, -6.0F, 0.0F, 11.0F, 19.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(58, 118).addBox(11.0F, -4.0F, -6.0F, 0.0F, 20.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(135, 50).addBox(4.0F, 2.0F, -5.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(135, 30).addBox(8.0F, 2.0F, -5.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 137).addBox(4.0F, 2.0F, -1.0F, 5.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(78, 138).addBox(5.0F, 2.0F, -5.0F, 3.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(70, 138).addBox(5.0F, 2.0F, 0.0F, 3.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(94, 133).addBox(8.0F, 2.0F, 0.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(127, 133).addBox(4.0F, 2.0F, 0.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(92, 31).addBox(4.0F, 2.0F, 4.0F, 5.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(22, 246).addBox(5.0F, 3.0F, -4.0F, 3.0F, 15.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(18.0F, -18.0F, 8.0F));

		PartDefinition cube_r25 = left_wing.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(92, 57).addBox(-6.5F, -1.8F, 0.0F, 10.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8432F, -7.6904F, 0.0F, 0.0F, 0.0F, 0.2182F));

		PartDefinition cube_r26 = left_wing.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(133, 8).addBox(0.6568F, 18.1904F, 0.0F, 11.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8432F, -7.6904F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r27 = left_wing.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(133, 95).addBox(-4.4432F, 0.0904F, 0.0F, 11.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8432F, -7.6904F, 0.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r28 = left_wing.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(47, 59).addBox(0.0F, -0.5F, -3.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0F, -4.5F, -3.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition fire3 = left_wing.addOrReplaceChild("fire3", CubeListBuilder.create().texOffs(0, 251).addBox(1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 251).addBox(-1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 254).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 254).addBox(-1.5F, 0.5F, 1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(6.5F, 17.5F, 2.5F));

		PartDefinition fire4 = left_wing.addOrReplaceChild("fire4", CubeListBuilder.create().texOffs(0, 239).addBox(1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 239).addBox(-1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 242).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 242).addBox(-1.5F, 0.5F, 1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(6.5F, 17.5F, -2.5F));

		PartDefinition right_wing = vtol.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(113, 31).addBox(-11.0F, -6.0F, 0.0F, 11.0F, 19.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(46, 118).addBox(-11.0F, -4.0F, -6.0F, 0.0F, 20.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(117, 129).addBox(-9.0F, 2.0F, -5.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(107, 129).addBox(-5.0F, 2.0F, -5.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 87).addBox(-9.0F, 2.0F, -1.0F, 5.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(137, 133).addBox(-8.0F, 2.0F, -5.0F, 3.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(42, 68).addBox(-8.0F, 2.0F, 0.0F, 3.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 129).addBox(-5.0F, 2.0F, 0.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(18, 129).addBox(-9.0F, 2.0F, 0.0F, 1.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(73, 82).addBox(-9.0F, 2.0F, 4.0F, 5.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(22, 246).addBox(-8.0F, 3.0F, -4.0F, 3.0F, 15.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-18.0F, -18.0F, 8.0F));

		PartDefinition cube_r29 = right_wing.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(103, 95).addBox(-5.3126F, 0.5802F, 0.0F, 11.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9284F, -7.4802F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition cube_r30 = right_wing.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(38, 116).addBox(-5.8F, -1.8F, 0.0F, 11.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.306F, 12.9226F, 0.0F, 0.0F, 0.0F, -0.2182F));

		PartDefinition cube_r31 = right_wing.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(130, 116).addBox(-4.2179F, -0.772F, 0.0F, 11.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9284F, -7.4802F, 0.0F, 0.0F, 0.0F, -0.2182F));

		PartDefinition cube_r32 = right_wing.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(56, 11).addBox(-11.0F, -0.5F, -3.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.5F, -3.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition fire2 = right_wing.addOrReplaceChild("fire2", CubeListBuilder.create().texOffs(0, 239).addBox(1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 239).addBox(-1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 242).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 242).addBox(-1.5F, 0.5F, 1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.5F, 17.5F, -2.5F));

		PartDefinition fire = right_wing.addOrReplaceChild("fire", CubeListBuilder.create().texOffs(0, 251).addBox(1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 251).addBox(-1.5F, 0.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 254).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 254).addBox(-1.5F, 0.5F, 1.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.5F, 17.5F, 2.5F));

		PartDefinition tail = vtol.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(226, 254).addBox(-0.5F, -13.0F, 61.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(111, 117).addBox(-3.0F, -8.9F, 45.6F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(84, 62).addBox(-4.0F, -9.4F, 52.6F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -17.7189F, -14.3102F));

		PartDefinition cube_r33 = tail.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(56, 0).addBox(0.0F, 0.5F, -10.0F, 0.0F, 5.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, 55.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition tail_wing_left = tail.addOrReplaceChild("tail_wing_left", CubeListBuilder.create().texOffs(48, 0).addBox(-9.0F, 1.7815F, -4.9049F, 9.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(12, 15).addBox(-13.0F, 1.7815F, -7.9049F, 4.0F, 0.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(32, 63).addBox(0.0F, -9.9185F, -4.5049F, 0.0F, 16.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(10, 65).addBox(0.0F, -7.5185F, -4.2049F, 0.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(240, 246).addBox(-0.1F, -6.0F, -5.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(240, 246).addBox(0.1F, -6.0F, -5.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(221, 20).addBox(-13.0F, 1.7004F, -8.0F, 12.0F, 0.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(226, 254).addBox(-0.5F, -10.7185F, -1.4049F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(17.0F, -8.2815F, 61.9049F));

		PartDefinition cube_r34 = tail_wing_left.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(56, 22).addBox(0.0F, 3.1F, 2.2F, 0.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.7F, 0.4F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r35 = tail_wing_left.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(84, 59).addBox(0.0F, -7.0F, -2.4F, 0.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9185F, 1.4951F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r36 = tail_wing_left.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(49, 76).addBox(-4.0F, -0.3F, -1.6F, 9.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9371F, 2.0815F, -4.9556F, 0.0F, -0.3491F, 0.0F));

		PartDefinition tail_wing_right = tail.addOrReplaceChild("tail_wing_right", CubeListBuilder.create().texOffs(0, 63).addBox(3.4904F, -12.6733F, -2.4488F, 0.0F, 16.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(18, 47).addBox(3.4904F, -10.2733F, -2.1488F, 0.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(240, 246).addBox(3.3904F, -9.2548F, -2.9439F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(240, 246).addBox(3.5904F, -9.2548F, -2.9439F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(221, 0).addBox(3.9904F, -1.0544F, -5.9439F, 12.0F, 0.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(226, 254).addBox(2.9904F, -13.4733F, 0.6512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-19.9904F, -5.5267F, 59.8488F));

		PartDefinition cube_r37 = tail_wing_right.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(0, 39).addBox(0.0F, 3.1F, 2.2F, 0.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4904F, -6.4548F, 2.4561F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r38 = tail_wing_right.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(12, 84).addBox(0.0F, -7.0F, -2.4F, 0.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4904F, -5.6733F, 3.5512F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r39 = tail_wing_right.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(12, 0).addBox(-5.25F, 0.0F, -5.0132F, 4.0F, 0.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(39, 42).addBox(-1.25F, 0.0F, -2.0132F, 9.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.2404F, -0.9733F, -0.8357F, 0.0436F, 0.0F, 3.1416F));

		PartDefinition cube_r40 = tail_wing_right.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(44, 62).addBox(-3.0023F, 0.0F, -4.1595F, 9.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.2404F, -0.9733F, -0.8357F, 0.0464F, -0.3487F, 3.1257F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		vtol.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}