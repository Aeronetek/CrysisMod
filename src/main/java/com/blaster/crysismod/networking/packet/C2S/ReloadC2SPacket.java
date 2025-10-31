package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.client.render.item.GunAnimationTriggers;
import com.blaster.crysismod.item.custom.GunItem;

import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.networking.packet.S2C.TriggerPlayerAnimationS2CPacket;
import com.blaster.crysismod.sound.ModSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ReloadC2SPacket {

    public ReloadC2SPacket() {
    }

    public ReloadC2SPacket(FriendlyByteBuf buf) {
    }

    public void toBytes(FriendlyByteBuf buf) {
    }

    public Boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
	        ServerPlayer player = context.getSender();
	        if (player != null) {
	            if (player.getMainHandItem().getItem() instanceof GunItem item) {
	                ItemStack stack = player.getMainHandItem();
	                CompoundTag nbt = stack.getOrCreateTag();

	                if (player.isCreative()) {
						if (nbt.contains(GunItem.AMMO_NBT_FLAG)) {
							nbt.putInt(GunItem.AMMO_NBT_FLAG, item.getClipSize());
							player.level().playSound(null, player.getOnPos(), ModSounds.RELOAD.get(), SoundSource.PLAYERS);
						}
	                } else {
						int currentAmmo = 0;
						if (nbt.contains(GunItem.AMMO_NBT_FLAG))
							currentAmmo = nbt.getInt(GunItem.AMMO_NBT_FLAG);

						if (currentAmmo < item.getClipSize()) {
							for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
								ItemStack itemStack = player.getInventory().getItem(i);
								if (itemStack.is(item.getAmmoType())) {
									int difference = item.getClipSize() - currentAmmo;
									int availableInThisStack = Math.min(difference, itemStack.getCount());

									if (!player.isCreative())
										itemStack.shrink(availableInThisStack);

									currentAmmo += availableInThisStack;
									player.level().playSound(null, player.getOnPos(), ModSounds.RELOAD.get(), SoundSource.PLAYERS);

									player.getCooldowns().addCooldown(item, 20);

									difference -= availableInThisStack;
									if (difference == 0)
										break;
								}
							}
						}

						nbt.putInt(GunItem.AMMO_NBT_FLAG, currentAmmo);
					}
	                
	            }
	        }
            
        });
        return true;
    }

}
