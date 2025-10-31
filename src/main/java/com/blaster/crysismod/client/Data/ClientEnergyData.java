package com.blaster.crysismod.client.Data;

import net.minecraft.util.Mth;

public class ClientEnergyData {
    private static float Energy;

    public static void set(float energy) {
        ClientEnergyData.Energy = Mth.clamp(energy,  0.0f, 100.0f);
    }

    public static float getEnergy() {
        return Energy;
    }
    public static int getEnergyInt() {
        return (int) Energy;
    }
}