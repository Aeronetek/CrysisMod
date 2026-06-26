package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.client.model.ModelWithRoot;
import com.blaster.crysismod.mixin_interfaces.AnimatedHumanoid;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Function;

// this mixin is an attempt at animating the player
@Mixin(HumanoidModel.class)
public class HumanoidModelMixin implements ModelWithRoot {
    ModelPart root;

    // when method is equal to "<init>" that is the constructor.
    // we are choosing the correct constructor based on parameters
    @Inject(method = "<init>(Lnet/minecraft/client/model/geom/ModelPart;Ljava/util/function/Function;)V", at = @At(value = "RETURN"))
    public void onConstructor(ModelPart pRoot, Function<ResourceLocation, RenderType> pRenderType, CallbackInfo ci) {
        this.root = pRoot;
    }

    // from my ModelWithRoot interface
    @Override
    public ModelPart root() {
        return root;
    }

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At(value = "RETURN"))
    public void setupAnim(LivingEntity entity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch, CallbackInfo ci) {
        AnimatedHumanoid humanoid = AnimatedHumanoid.get(getThis());
        if (humanoid != null) {
            humanoid.setupAnim(entity, getThis());
        }
    }

    HumanoidModel<?> getThis() {
        return (HumanoidModel<?>) (Object) this;
    }

}
