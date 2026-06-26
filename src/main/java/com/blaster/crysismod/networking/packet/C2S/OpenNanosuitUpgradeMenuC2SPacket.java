package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.inventory.upgrade_menu.NanosuitUpgradeMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class OpenNanosuitUpgradeMenuC2SPacket {
    private final boolean open;

    public OpenNanosuitUpgradeMenuC2SPacket(boolean open) {
        this.open = open;
    }

    public OpenNanosuitUpgradeMenuC2SPacket(FriendlyByteBuf buf) {
        this.open = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBoolean(open);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();

                if (player == null)
                    return;

                if (open)
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("container.nanosuit_upgrade_menu");
                        }

                        @Nullable
                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            return new NanosuitUpgradeMenu(id, inventory);
                        }
                    });
                else
                    player.closeContainer();
        });
        return true;
    }
}
