package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

import javax.naming.OperationNotSupportedException;

public class AnimatableItemModel<T extends CustomItemRenderer> extends HierarchicalModel<Entity> {
    public final ModelPart root;
    AnimatableItemModel(ModelLayerLocation location) {
        this.root = Minecraft.getInstance().getEntityModels().bakeLayer(location);
    }
    @Override
    public ModelPart root() {
        return this.root;
    }


    public void setupAnim(T renderer, ItemStack stack, Entity pEntity) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
    }

    @Override
    @Deprecated(since = "setupAnim(Entity, float, float, float, float, float) is not allowed to be called on an AnimatableItemModel, call setupAnim(T, ItemStack, Entity) instead")
    public final void setupAnim(Entity pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        CrysisMod.LOGGER.error("setupAnim(Entity, float, float, float, float, float) is not allowed to be called on an AnimatableItemModel, call setupAnim(T, ItemStack, Entity) instead");
    }
}
