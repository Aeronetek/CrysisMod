package com.blaster.crysismod.inventory.mod_container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;

public class ModChestMenuGenerator {

    public static ChestMenu oneRow(int containerId, Inventory inventory, Container container) {
        return new ChestMenu(MenuType.GENERIC_9x1, containerId, inventory, container, 1);
    }
    public static ChestMenu twoRows(int containerId, Inventory inventory, Container container) {
        return new ChestMenu(MenuType.GENERIC_9x2, containerId, inventory, container, 2);
    }
    public static ChestMenu threeRows(int containerId, Inventory inventory, Container container) {
        return new ChestMenu(MenuType.GENERIC_9x3, containerId, inventory, container, 3);
    }
    public static ChestMenu fourRows(int containerId, Inventory inventory, Container container) {
        return new ChestMenu(MenuType.GENERIC_9x4, containerId, inventory, container, 4);
    }
    public static ChestMenu fiveRows(int containerId, Inventory inventory, Container container) {
        return new ChestMenu(MenuType.GENERIC_9x5, containerId, inventory, container, 5);
    }
    public static ChestMenu sixRows(int containerId, Inventory inventory, Container container) {
        return new ChestMenu(MenuType.GENERIC_9x6, containerId, inventory, container, 6);
    }

}