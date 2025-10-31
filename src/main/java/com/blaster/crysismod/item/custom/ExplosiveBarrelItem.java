package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.explosive.ExplosiveBarrel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.Vec3;

public class ExplosiveBarrelItem extends Item {
    public ExplosiveBarrelItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        if (pContext.getLevel().isClientSide)
            return super.useOn(pContext);

        BlockPos pos = pContext.getClickedPos().offset(pContext.getClickedFace().getNormal());
        ExplosiveBarrel barrel = new ExplosiveBarrel(ModEntityTypes.EXPLOSIVE_BARREL.get(), pContext.getLevel()); {
            barrel.setPos(Vec3.atBottomCenterOf(pos));
        }

        pContext.getLevel().addFreshEntity(barrel);

        return super.useOn(pContext);
    }
}
