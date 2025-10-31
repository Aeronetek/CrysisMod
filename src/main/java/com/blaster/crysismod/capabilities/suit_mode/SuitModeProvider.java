package com.blaster.crysismod.capabilities.suit_mode;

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

public class SuitModeProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<SuitModeCapability> SUIT_MODE = CapabilityManager.get(new CapabilityToken<SuitModeCapability>() {
    });
    private SuitModeCapability modeCapability = null;
    private final LazyOptional<SuitModeCapability> optional = LazyOptional.of(this::getOrCreateSuitModeCapability);

    private SuitModeCapability getOrCreateSuitModeCapability() {
        if (modeCapability == null){
            this.modeCapability = new SuitModeCapability();
        }
        return this.modeCapability;
    }
    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap==SUIT_MODE){
            return optional.cast();
        }
        return LazyOptional.empty();
    }
    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        getOrCreateSuitModeCapability().saveNBT(nbt);
        return nbt;
    }
    @Override
    public void deserializeNBT(CompoundTag nbt) {
        getOrCreateSuitModeCapability().loadNBT(nbt);
    }
}
