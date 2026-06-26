package com.blaster.crysismod.client.animations;

import com.blaster.crysismod.client.model.ModelWithRoot;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ModPlayerAnimator {

    public static void animate(HumanoidModel<?> pModel, AnimationDefinition pAnimationDefinition, long pAccumulatedTime, float pScale, Vector3f pAnimationVecCache) {
        float seconds = getElapsedSeconds(pAnimationDefinition, pAccumulatedTime);

        for(Map.Entry<String, List<AnimationChannel>> entry : pAnimationDefinition.boneAnimations().entrySet()) {
            Optional<ModelPart> optional = getAnyDescendantWithName(pModel, entry.getKey());
            List<AnimationChannel> list = entry.getValue();
            optional.ifPresent((modelPart) -> {
                list.forEach((animationChannel) -> {
                    Keyframe[] akeyframe = animationChannel.keyframes();
                    int currentKeyFrameIndex = Math.max(0, Mth.binarySearch(0, akeyframe.length, (keyFrameIndex) -> {
                        return seconds <= akeyframe[keyFrameIndex].timestamp();
                    }) - 1);
                    int j = Math.min(akeyframe.length - 1, currentKeyFrameIndex + 1);
                    Keyframe keyframe = akeyframe[currentKeyFrameIndex];
                    Keyframe nextKeyframe = akeyframe[j];
                    float secondsToCompletion = seconds - keyframe.timestamp();
                    float progress;
                    if (j != currentKeyFrameIndex) {
                        progress = Mth.clamp(secondsToCompletion / (nextKeyframe.timestamp() - keyframe.timestamp()), 0.0F, 1.0F);
                    } else {
                        progress = 0.0F;
                    }

                    nextKeyframe.interpolation().apply(pAnimationVecCache, progress, akeyframe, currentKeyFrameIndex, j, pScale);
                    animationChannel.target().apply(modelPart, pAnimationVecCache);
                });
            });
        }
    }

    public static Optional<ModelPart> getAnyDescendantWithName(HumanoidModel<?> model, String pName) {
        ModelPart root = ModelWithRoot.get(model).root();
        return pName.equals("root") ? Optional.of(root) : root.getAllParts().filter((modelpart) -> {
            return modelpart.hasChild(pName);
        }).findFirst().map((modelpart) -> {
            return modelpart.getChild(pName);
        });
    }

    public static float getElapsedSeconds(AnimationDefinition pAnimationDefinition, long pAccumulatedTime) {
        float f = (float)pAccumulatedTime / 1000.0F;
        return pAnimationDefinition.looping() ? f % pAnimationDefinition.lengthInSeconds() : f;
    }

}
