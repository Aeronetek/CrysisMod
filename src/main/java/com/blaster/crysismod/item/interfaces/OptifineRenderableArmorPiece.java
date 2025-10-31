package com.blaster.crysismod.item.interfaces;

import com.blaster.crysismod.item.interfaces.ItemModelHiddenFromServer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.Entity;

import java.util.function.Consumer;

public interface OptifineRenderableArmorPiece {
    void getModel(Consumer<ItemModelHiddenFromServer<HumanoidModel<? extends Entity>>> shipment);
}
