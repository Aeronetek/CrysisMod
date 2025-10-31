package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.item.custom.NanosuitItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class UpgradeSyncC2SPAcket {
    private final EquipmentSlot slot;
    private final byte[] unlockedUpgradeIndecies;

    public UpgradeSyncC2SPAcket(EquipmentSlot slot, byte[] unlockedUpgradeIndecies) {
        this.slot = slot;
        this.unlockedUpgradeIndecies = unlockedUpgradeIndecies;
    }

    public UpgradeSyncC2SPAcket(FriendlyByteBuf buf) {
        slot = EquipmentSlot.values()[buf.readInt()];
        unlockedUpgradeIndecies = buf.readByteArray();
    }

    public void toBytes(FriendlyByteBuf buf) {
        int i = 0;
        for (; i < EquipmentSlot.values().length; i++) {
            if (EquipmentSlot.values()[i] == slot)
                break;
        }
        buf.writeInt(i);
        buf.writeByteArray(unlockedUpgradeIndecies);
    }

    public Boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
                return;
            ItemStack stack = player.getItemBySlot(slot);
            CompoundTag tag = stack.getOrCreateTag();
            tag.putByteArray("unlockedUpgrades", unlockedUpgradeIndecies);
        });
        return true;
    }

}
