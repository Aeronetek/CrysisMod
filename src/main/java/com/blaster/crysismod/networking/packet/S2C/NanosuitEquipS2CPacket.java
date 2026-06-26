package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.function.Supplier;

public class NanosuitEquipS2CPacket {
    public enum Action {
        Equip, UnEquip
    }

    private final UUID player;
    private final ItemStack item;
    private final Action action;

    public NanosuitEquipS2CPacket(@NotNull Player player, @NotNull ItemStack item, Action action) {
        this.player = player.getUUID();
        this.item = item;
        this.action = action;
    }

    public NanosuitEquipS2CPacket(FriendlyByteBuf buf) {
        this.player = buf.readUUID();
        this.item = buf.readItem();
        this.action = Action.values()[buf.readInt()];
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUUID(this.player);
        buf.writeItem(this.item);
        buf.writeInt(this.action.ordinal());
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Level level = CrysisMod.GetProxy().getLevelOverworld();

            if (level == null)
                return;

            Player player = level.getPlayerByUUID(this.player);

            if (player == null)
                return;

            if (action == Action.Equip) {
                if (!NanosuitUtilities.HasNanosuit(player)) {
                    Nanosuit nanosuit = ((NanosuitItem) this.item.getItem()).createNanosuit(player);
                    {
                        NanosuitUtilities.SetNanosuit(player, nanosuit);
                        nanosuit.onEquipClient();
                    }
                }
            } else {
                Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
                if (nanosuit != null)
                    nanosuit.onUnEquipClient();
                NanosuitUtilities.SetNanosuit(player, null);
            }
        });
        return true;
    }

}
