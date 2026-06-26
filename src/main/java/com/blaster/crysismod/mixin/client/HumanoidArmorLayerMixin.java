package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.mixin_interfaces.HumanoidArmorLayerModelExtractor;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(HumanoidArmorLayer.class)
public abstract class HumanoidArmorLayerMixin<T extends LivingEntity, M extends HumanoidModel<LivingEntity>, A extends HumanoidModel<LivingEntity>>{
    private static HumanoidArmorLayerModelExtractor<HumanoidModel<LivingEntity>> Consumer = new HumanoidArmorLayerModelExtractor<HumanoidModel<LivingEntity>>();

    @Shadow
    protected abstract A getArmorModel(EquipmentSlot pSlot);
    @Shadow
    protected abstract void renderArmorPiece(PoseStack pPoseStack, MultiBufferSource pBuffer, T pLivingEntity, EquipmentSlot pSlot, int pPackedLight, A pModel);

    @Unique
    A getArmorModel(T pLivingEntity, EquipmentSlot pSlot) {
        ItemStack itemStack = pLivingEntity.getItemBySlot(pSlot);
        return (A) IClientItemExtensions.of(itemStack).getGenericArmorModel(
            pLivingEntity, itemStack, pSlot, this.getArmorModel(pSlot)
        );
    }

    // Let's replace the vanilla armor model with mine when your wearing a nanosuitItem
    // Yes forge has a way to do this, but optifine breaks it, probably with a mixin of their own
    // Two can play at the mixin game though.
    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At("HEAD"), cancellable = true)
    private void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, T pLivingEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTicks, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch, CallbackInfo ci) {
        this.renderArmorPiece(
            pPoseStack, pBuffer, pLivingEntity, EquipmentSlot.CHEST, pPackedLight,
            this.getArmorModel(pLivingEntity, EquipmentSlot.CHEST)
        );
        this.renderArmorPiece(
            pPoseStack, pBuffer, pLivingEntity, EquipmentSlot.LEGS, pPackedLight,
            this.getArmorModel(pLivingEntity, EquipmentSlot.LEGS)
        );
        this.renderArmorPiece(
            pPoseStack, pBuffer, pLivingEntity, EquipmentSlot.FEET, pPackedLight,
            this.getArmorModel(pLivingEntity, EquipmentSlot.FEET)
        );
        this.renderArmorPiece(
            pPoseStack, pBuffer, pLivingEntity, EquipmentSlot.HEAD, pPackedLight,
            this.getArmorModel(pLivingEntity, EquipmentSlot.HEAD)
        );
        ci.cancel();
    }

}
