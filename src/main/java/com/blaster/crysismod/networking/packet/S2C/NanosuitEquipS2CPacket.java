package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.item.custom.NanosuitItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.EquipmentSlot;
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
    private final ItemStack from, to;
    private final EquipmentSlot slot;
    private final Action action;

    public NanosuitEquipS2CPacket(@NotNull Player player, @NotNull ItemStack from, @NotNull ItemStack to, EquipmentSlot slot, Action action) {
        this.player = player.getUUID();
        this.from = from;
        this.to = to;
        this.slot = slot;
        this.action = action;
    }

    public NanosuitEquipS2CPacket(FriendlyByteBuf buf) {
        this.player = buf.readUUID();
        this.from = buf.readItem();
        this.to = buf.readItem();
        this.slot = EquipmentSlot.values()[buf.readInt()];
        this.action = Action.values()[buf.readInt()];
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUUID(this.player);
        buf.writeItem(this.from);
        buf.writeItem(this.to);
        buf.writeInt(this.slot.ordinal());
        buf.writeInt(this.action.ordinal());
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Level level = CrysisMod.getProxy().getLevel();

            if (level == null)
                return;

            Player player = level.getPlayerByUUID(this.player);

            if (player == null)
                return;

            if (action == Action.Equip) {
                NanosuitItem item = (NanosuitItem) to.getItem();
                item.onEquipClient(player, from, to, slot);
            } else {
                NanosuitItem item = (NanosuitItem) from.getItem();
                item.onUnEquipClient(player, from, to, slot);
            }
        });
        return true;
    }

}
