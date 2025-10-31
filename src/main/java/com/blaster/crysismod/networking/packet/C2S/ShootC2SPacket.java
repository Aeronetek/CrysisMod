package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.item.custom.GunItem;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.interfaces.ShootPacket;
import com.blaster.crysismod.networking.packet.S2C.StopShootingS2CPacket;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ShootC2SPacket implements ShootPacket {

    public ShootC2SPacket() {
    	
    }

    public ShootC2SPacket(FriendlyByteBuf buf) {
    	
    }

    public void toBytes(FriendlyByteBuf buf) {
    	
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
            	return;
            
            ServerLevel level = player.serverLevel();
            ItemStack stack = player.getMainHandItem();
            if (!(stack.getItem() instanceof GunItem item))
            	return;
            
            if (item.canShoot(player)) {
                    player.awardStat(Stats.ITEM_USED.get(item));
                    CompoundTag nbt = stack.getOrCreateTag();
                    if (!nbt.contains(GunItem.AMMO_NBT_FLAG))
                        nbt.putInt(GunItem.AMMO_NBT_FLAG, item.getClipSize());
                    int currentAmmo = nbt.getInt(GunItem.AMMO_NBT_FLAG);
                    if (!player.isCreative()) {
                        currentAmmo--;
                        nbt.putInt(GunItem.AMMO_NBT_FLAG, currentAmmo);
                    }
                    if (item.fireParticle() != null) {
                        Vec3 itemVec = player.getHandHoldingItemAngle(item);
                        level.sendParticles(item.fireParticle(), player.getX() + itemVec.x, player.getY() + itemVec.y + 1.5, player.getZ() + itemVec.z, 1, 0.0d, 0.0d, 0.0d, 0.0d);
                    }
                    item.shoot(player, level);
                    level.playSound(null, player.getX(), player.getY(), player.getZ(), item.getFireSound(), SoundSource.PLAYERS, 5.0F, 0.85F);
            } else {
                Messages.sendToPlayer(new StopShootingS2CPacket(), player);
                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 5.0f, 0.85f);
            }
        });
        return true;
    }

}
