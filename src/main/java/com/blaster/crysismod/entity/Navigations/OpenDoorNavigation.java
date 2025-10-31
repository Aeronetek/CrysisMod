package com.blaster.crysismod.entity.Navigations;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;

public class OpenDoorNavigation extends GroundPathNavigation {

    BlockState openedDoor = null;
    BlockPos openedDoorPos = null;

    public OpenDoorNavigation(Mob pMob, Level pLevel) {
        super(pMob, pLevel);
    }

    @Override
    public void tick() {
        super.tick();
        Level level = mob.level();
        BlockPos pos = BlockPos.containing(this.getTempMobPos());
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof DoorBlock block) {
            if (!block.isOpen(state)) {
                block.setOpen(this.mob, level, state, pos, true);
                this.openedDoor = state;
                this.openedDoorPos = pos;
            }
        } else if (this.openedDoor != null) {
            ((DoorBlock) this.openedDoor.getBlock()).setOpen(this.mob, level, this.openedDoor, this.openedDoorPos, false);
            this.openedDoor = null;
            this.openedDoorPos = null;
        }
    }
}
