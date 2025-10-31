package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ProjectileOwnerSyncS2CPacket {

    final int ownerId;
    final int projectileId;

    public ProjectileOwnerSyncS2CPacket(Entity owner, Projectile projectile) {
        this.ownerId = owner.getId();
        this.projectileId = projectile.getId();
    }

    public ProjectileOwnerSyncS2CPacket(FriendlyByteBuf buf) {
        this.ownerId = buf.readInt();
        this.projectileId = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(this.ownerId);
        buf.writeInt(this.projectileId);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Level level = CrysisMod.getProxy().getLevel();
            if (level == null)
                return;
            Entity owner = level.getEntity(ownerId);
            Projectile projectile = (Projectile) level.getEntity(projectileId);

            projectile.setOwner(owner);
        });
        return true;
    }
}