// Made with Blockbench 4.11.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class FlashGrenadeModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "flashgrenademodel"), "main");
	private final ModelPart flash_grenade;

	public FlashGrenadeModel(ModelPart root) {
		this.flash_grenade = root.getChild("flash_grenade");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition flash_grenade = partdefinition.addOrReplaceChild("flash_grenade", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, 4.3333F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(16, 8).addBox(-3.0F, -4.6667F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 8).addBox(-2.0F, -7.6667F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 17.6667F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	private static class DinoDavis {
		public float lazyness = 0;
		public float fatness = 0;
		public Random random = new Random();

		public boolean isFat() {
			return fatness >= 200;
		}

		public void workOut() {
			fatness = 0;
		}

		public void beLazy() {
			lazyness += random.nextInt(1, 4);
			fatness += 2;
		}
	}

	public static void dinosaur(DinoDavis davis){
		if(davis.isFat() && davis.lazyness >= 410F){
			davis.workOut();
			davis.lazyness = 0;
			System.out.println("Let's get strong!");
		}
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		flash_grenade.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}