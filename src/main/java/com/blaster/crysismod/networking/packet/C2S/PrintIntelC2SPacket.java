package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.block.entity.IntelComputerBlockEntity;
import com.blaster.crysismod.tags.ModStructureTags;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public class PrintIntelC2SPacket {
    private final ItemStackHandler itemStackHandler;
    private final BlockPos pos;

    public PrintIntelC2SPacket(ItemStackHandler itemStackHandler, BlockPos pos) {
        this.itemStackHandler = itemStackHandler;
        this.pos = pos;
    }

    public PrintIntelC2SPacket(FriendlyByteBuf buf) {
        List<ItemStack> collection = buf.readCollection(ArrayList::new, FriendlyByteBuf::readItem);
        itemStackHandler = new ItemStackHandler(collection.size());
        for (int i = 0; i < collection.size(); i++) {
            itemStackHandler.insertItem(i, collection.get(i), false);
        }

        this.pos = buf.readBlockPos();
    }

    public void toBytes(FriendlyByteBuf buf) {
        Collection<ItemStack> list = new ArrayList<>();
        for(int i = 0; i < itemStackHandler.getSlots(); i++) {
            list.add(itemStackHandler.getStackInSlot(i));
        }

        buf.writeCollection(list, FriendlyByteBuf::writeItem);
        buf.writeBlockPos(pos);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
        
                ServerPlayer player = context.getSender();
                if (player != null) {
                    ServerLevel serverLevel = player.serverLevel();
                    BlockPos blockpos = serverLevel.findNearestMapStructure(ModStructureTags.MILITARY_BASE, pos, 100, true);
                    if (blockpos != null) {
                        ItemStack itemstack = MapItem.create(serverLevel, blockpos.getX(), blockpos.getZ(), (byte) 2, true, true);
                        MapItem.renderBiomePreviewMap(serverLevel, itemstack);
                        MapItemSavedData.addTargetDecoration(itemstack, blockpos, "+", MapDecoration.Type.RED_X);
                        itemstack.setHoverName(Component.translatable("filled_map.military_base"));
                        if (serverLevel.getBlockEntity(pos) instanceof IntelComputerBlockEntity entity) {
                            entity.itemHandler.setStackInSlot(0, itemstack);
                        }
                    } else {
                        if (serverLevel.getBlockEntity(pos) instanceof IntelComputerBlockEntity entity) {
                            entity.itemHandler.setStackInSlot(0, new ItemStack(Items.MAP));
                        }
                    }
                }
         
        });
        return true;
    }
}