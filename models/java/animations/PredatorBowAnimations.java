// Save this class in your mod and generate all required imports

/**
 * Made with Blockbench 4.12.5
 * Exported for Minecraft version 1.19 or later with Mojang mappings
 * @author Author
 */
public class PredatorBowModelAnimation {
	public static final AnimationDefinition LOWER_BOW_TO_WALK = AnimationDefinition.Builder.withLength(0.75F)
		.addAnimation("Bow", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.125F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(0.625F, KeyframeAnimations.degreeVec(33.5198F, -51.801F, 4.1019F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("Bow", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.125F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(0.625F, KeyframeAnimations.posVec(-12.0F, -4.75F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.build();
}