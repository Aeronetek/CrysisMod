package com.blaster.crysismod.inventory;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.inventory.arsenal.ArsenalMenu;
import com.blaster.crysismod.inventory.centrifuge.CentrifugeMenu;
import com.blaster.crysismod.inventory.intel_computer.IntelComputerMenu;
import com.blaster.crysismod.inventory.upgrade_menu.NanosuitUpgradeMenu;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.network.IContainerFactory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {

    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(ForgeRegistries.MENU_TYPES, CrysisMod.MODID);

    public static final RegistryObject<MenuType<IntelComputerMenu>> INTEL_COMPUTER_MENU = registerMenuType("intel_computer_menu", IntelComputerMenu::new);
    public static final RegistryObject<MenuType<CentrifugeMenu>> CENTRIFUGE = registerMenuType("centrifuge", CentrifugeMenu::new);
    public static final RegistryObject<MenuType<NanosuitUpgradeMenu>> NANOSUIT_UPGRADE_MENU = registerMenuType("nanosuit_upgrade_menu", NanosuitUpgradeMenu::new);
    public static final RegistryObject<MenuType<ArsenalMenu>> ARSENAL = registerMenuType("arsenal", ArsenalMenu::new);

    private static <T extends AbstractContainerMenu> RegistryObject<MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory) {
        return MENU_TYPES.register(name, () -> IForgeMenuType.create(factory));
    }

    public static void register(IEventBus eventBus){
        MENU_TYPES.register(eventBus);
    }
}
