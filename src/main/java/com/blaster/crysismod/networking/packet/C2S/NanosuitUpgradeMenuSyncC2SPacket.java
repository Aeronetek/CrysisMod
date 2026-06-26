package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.inventory.upgrade_menu.NanosuitUpgradeMenu;
import com.blaster.crysismod.inventory.upgrade_menu.NanosuitUpgradeScreen;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.NanosuitArmorUpgrade;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class NanosuitUpgradeMenuSyncC2SPacket {

    public final int selectedItem;
    public final int selectedUpgradeIndex;
    public final NanosuitArmorUpgrade armorUpgrade;
    public final NanosuitUpgradeScreen.UpgradePage currentPage;
    public final boolean unlockConflicingUpgrades;


    public static NanosuitUpgradeMenuSyncC2SPacket create(final NanosuitUpgradeMenu menu, final int selectedItem, final int selectedUpgradeIndex,
                                                   final NanosuitArmorUpgrade armorUpgrade, final NanosuitUpgradeScreen.UpgradePage currentPage, boolean unlockConflicingUpgrades) {
        menu.selectedItem = selectedItem;
        menu.selectedUpgradeIndex = selectedUpgradeIndex;
        menu.armorUpgrade = armorUpgrade;
        menu.currentPage = currentPage;
        menu.unlockConflicingUpgrades = unlockConflicingUpgrades;
        return new NanosuitUpgradeMenuSyncC2SPacket(selectedItem, selectedUpgradeIndex, armorUpgrade, currentPage, unlockConflicingUpgrades);
    }

    private NanosuitUpgradeMenuSyncC2SPacket(final int selectedItem, final int selectedUpgradeIndex,
                                            final NanosuitArmorUpgrade armorUpgrade, final NanosuitUpgradeScreen.UpgradePage currentPage, boolean unlockConflicingUpgrades) {
        this.selectedItem = selectedItem;
        this.selectedUpgradeIndex = selectedUpgradeIndex;
        this.armorUpgrade = armorUpgrade;
        this.currentPage = currentPage;
        this.unlockConflicingUpgrades = unlockConflicingUpgrades;
    }

    public NanosuitUpgradeMenuSyncC2SPacket(FriendlyByteBuf buf) {
        this.selectedItem = buf.readInt();
        this.selectedUpgradeIndex = buf.readInt();
        Enchantment enchantment = BuiltInRegistries.ENCHANTMENT.get(buf.readResourceLocation()); {
            if (enchantment != null)
                this.armorUpgrade = new NanosuitArmorUpgrade(enchantment);
            else
                this.armorUpgrade = null;
        }
        this.currentPage = NanosuitUpgradeScreen.UpgradePage.values()[buf.readInt()];
        this.unlockConflicingUpgrades = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(this.selectedItem);
        buf.writeInt(this.selectedUpgradeIndex);

        String location = "";
        if (this.armorUpgrade != null)
            location = BuiltInRegistries.ENCHANTMENT.getKey(this.armorUpgrade.upgrade).toString();
        buf.writeUtf(location);
        buf.writeInt(this.currentPage.ordinal());
        buf.writeBoolean(this.unlockConflicingUpgrades);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();

            if (player == null)
                return;

            AbstractContainerMenu menu = player.containerMenu;

            if (!(menu instanceof NanosuitUpgradeMenu nanosuitMenu))
                return;

            nanosuitMenu.receivePacket(this);
        });
        return true;
    }
}
