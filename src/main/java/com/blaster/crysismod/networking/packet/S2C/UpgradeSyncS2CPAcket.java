package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public class UpgradeSyncS2CPAcket {
    private final UUID player;
    private final EquipmentSlot slot;
    private final byte[] unlockedUpgradeIndecies;

    public UpgradeSyncS2CPAcket(Player player, EquipmentSlot slot, byte[] unlockedUpgradeIndecies) {
        this.player = player.getUUID();
        this.slot = slot;
        this.unlockedUpgradeIndecies = unlockedUpgradeIndecies;
    }

    public UpgradeSyncS2CPAcket(FriendlyByteBuf buf) {
        this.player = buf.readUUID();
        this.slot = EquipmentSlot.values()[buf.readInt()];
        this.unlockedUpgradeIndecies = buf.readByteArray();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUUID(this.player);
        buf.writeInt(this.slot.ordinal());
        buf.writeByteArray(this.unlockedUpgradeIndecies);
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

            ItemStack stack = player.getItemBySlot(slot);
            CompoundTag tag = stack.getOrCreateTag();
            tag.putByteArray("unlockedUpgrades", this.unlockedUpgradeIndecies);
        });
        return true;
    }

}
