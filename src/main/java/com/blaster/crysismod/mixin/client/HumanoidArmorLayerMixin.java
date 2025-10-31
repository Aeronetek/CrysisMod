package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.mixin_interfaces.HumanoidArmorLayerModelExtractor;
import com.blaster.crysismod.item.interfaces.OptifineRenderableArmorPiece;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;


@Mixin(HumanoidArmorLayer.class)
public abstract class HumanoidArmorLayerMixin<T extends LivingEntity, M extends HumanoidModel<LivingEntity>, A extends HumanoidModel<LivingEntity>>{
    private static HumanoidArmorLayerModelExtractor<HumanoidModel<LivingEntity>> Consumer = new HumanoidArmorLayerModelExtractor<HumanoidModel<LivingEntity>>();

    // Let's replace the vanilla armor model with mine when your wearing a nanosuitItem
    // Yes forge has a way to do this, but optifine breaks it, probably with a mixin of their own
    // Two can play at the mixin game though.
    @ModifyVariable(method = "renderArmorPiece", at = @At("HEAD"), argsOnly = true)
    private A renderArmorPiece( A pModel, PoseStack pPoseStack, MultiBufferSource pBuffer, T pLivingEntity, EquipmentSlot pSlot, int pPackedLight) {
        ItemStack itemstack = pLivingEntity.getItemBySlot(pSlot);
        if (itemstack.getItem() instanceof OptifineRenderableArmorPiece piece) {
            // we send this 'HumanoidArmorLayerModelExtractor' which implements 'Consumer<ItemModelHiddenFromServer<HumanoidModel<? extends Entity>>>'
            // to the 'OptifineRenderableArmorPiece' class when we call 'getModel();'
            // then the 'OptifineRenderableArmorPiece' will insert a 'new ItemModelHiddenFromServer() {}'
            // and the 'HumanoidArmorLayerModelExtractor' will set it's 'this.model' field to the hidden model inside the 'ItemModelHiddenFromServer' passed in
            Consumer.setContext(pLivingEntity, itemstack, pSlot, pModel);
            piece.getModel(Consumer);

            pModel = (A) Consumer.model;
        }
        return pModel;
    }

}
