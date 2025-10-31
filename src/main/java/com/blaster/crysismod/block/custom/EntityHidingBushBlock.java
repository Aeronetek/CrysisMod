package com.blaster.crysismod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class EntityHidingBushBlock extends BushBlock {

    public static final double MAX_ENTITY_SPEED = 0.01;

    public EntityHidingBushBlock(@NotNull Properties properties) {
        super(properties);
    }

    @Override
    public boolean canSurvive(@NotNull BlockState state, @NotNull LevelReader level, @NotNull BlockPos pos) {
        return true;
    }

    @Override
    public void entityInside(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Entity entity) {
        Vec3 delta = entity.getDeltaMovement();
        entity.setDeltaMovement(new Vec3(Mth.clamp(delta.x, -MAX_ENTITY_SPEED, MAX_ENTITY_SPEED), delta.y, Mth.clamp(delta.z, -MAX_ENTITY_SPEED, MAX_ENTITY_SPEED)));
    }
}
