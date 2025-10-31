package com.blaster.crysismod.capabilities.energy;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EnergyProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<Energy> ENERGY = CapabilityManager.get(new CapabilityToken<Energy>() {
    });
    private Energy energy = null;
    private final LazyOptional<Energy> optional = LazyOptional.of(this::createEnergy);
    private Energy createEnergy() {
        if (energy == null){
            this.energy = new Energy();
        }
        return this.energy;
    }
    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap==ENERGY){
            return optional.cast();
        }
        return LazyOptional.empty();
    }
    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        createEnergy().saveNBT(nbt);
        return nbt;
    }
    @Override
    public void deserializeNBT(CompoundTag nbt) {
        createEnergy().loadNBT(nbt);
    }
}
