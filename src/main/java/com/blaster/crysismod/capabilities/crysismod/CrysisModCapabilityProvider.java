package com.blaster.crysismod.capabilities.crysismod;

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

public class CrysisModCapabilityProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<CrysisModCapability> VALUES = CapabilityManager.get(new CapabilityToken<CrysisModCapability>() {
    });

    private CrysisModCapability modCapability = null;
    private final LazyOptional<CrysisModCapability> capability = LazyOptional.of(this::getOrCreateCrysisModCapability);

    private CrysisModCapability getOrCreateCrysisModCapability() {
        if (modCapability == null){
            this.modCapability = new CrysisModCapability();
        }
        return this.modCapability;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap==VALUES){
            return capability.cast();
        }
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        getOrCreateCrysisModCapability().saveNBT(nbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        getOrCreateCrysisModCapability().loadNBT(nbt);
    }

}
