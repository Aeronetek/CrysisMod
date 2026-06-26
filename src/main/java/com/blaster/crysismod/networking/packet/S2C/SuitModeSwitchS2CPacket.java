package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.function.Supplier;

public class SuitModeSwitchS2CPacket {
    private final UUID player;
    private final int mode;

    // private because you should use SuitModeSwitchC2SPacket.send() instead
    public SuitModeSwitchS2CPacket(Player player, int mode) {
        this.player = player.getUUID();
        this.mode = mode;
    }

    public SuitModeSwitchS2CPacket(FriendlyByteBuf buf) {
        this.player = buf.readUUID();
        this.mode = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
            buf.writeUUID(this.player);
            buf.writeInt(this.mode);
    }

    public Boolean handle(Supplier<NetworkEvent.Context> supplier) {

        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {

            Level level = CrysisMod.GetProxy().getLevelOverworld();
            if (level == null)
                return;

            Player player = level.getPlayerByUUID(this.player);
            if (player == null)
                return;

            ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);
            if (!modPlayer.hasNanosuit()) {
                modPlayer.setNanosuit(NanosuitUtilities.ForceGetNanosuitChestplate(modPlayer.get()).createNanosuit(modPlayer.get()));
            }

            @NotNull Nanosuit nanosuit = modPlayer.getNanosuit();
            {
                SuitMode mode = SuitMode.TranslateModeFromInt(this.mode);

                nanosuit.switchSuitModeServer(mode);
            }

        });

        return true;
    }
}
