package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.item.interfaces.IModeSwitchable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ItemSwitchModeC2SPacket {


    public ItemSwitchModeC2SPacket(){

    }
    public ItemSwitchModeC2SPacket(FriendlyByteBuf buf){

    }
    public void toBytes(FriendlyByteBuf buf) {

    }

    public Boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(()->{
           
                ServerPlayer player = context.getSender();
                if (player != null) {
                    ServerLevel level = player.serverLevel();
                    level.playSound(null, player.getOnPos(), SoundEvents.ARMOR_EQUIP_IRON, SoundSource.PLAYERS, 5.0f, 0.9f);
                    ItemStack handItem = player.getMainHandItem();
                    ((IModeSwitchable) handItem.getItem()).switchMode(handItem, player);
                }
        });
        return true;
    }

}
