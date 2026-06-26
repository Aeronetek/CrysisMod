package com.blaster.crysismod.client.model;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;

public interface ModelWithRoot {
    ModelPart root();

    static ModelWithRoot get(HumanoidModel<?> model) {
        return (ModelWithRoot) model;
    }
}
