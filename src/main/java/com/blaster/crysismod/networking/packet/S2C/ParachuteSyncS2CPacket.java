package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class ParachuteSyncS2CPacket {
    private final int parachute;

    public ParachuteSyncS2CPacket(@Nullable Parachute parachute) {
        if (parachute != null)
            this.parachute = parachute.getId();
        else
            this.parachute = -1;
    }

    public ParachuteSyncS2CPacket(FriendlyByteBuf buf) {
        parachute = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(parachute);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Level level = CrysisMod.GetProxy().getLevelOverworld();

            if (level == null)
                return;

            @Nullable Parachute parachute = (Parachute) level.getEntity(this.parachute);

            ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(CrysisMod.GetProxy().getMainClientPlayer());
            Nanosuit nanosuit = modPlayer.getNanosuit();
            if (nanosuit != null)
                nanosuit.setParachute(parachute);
        });
        return true;
    }
}
