package com.blaster.crysismod.item;

import com.blaster.crysismod.item.custom.MinigunItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import static net.minecraft.client.renderer.item.ItemProperties.register;

public class ModItemProperties {
    public static int DRAW_WEIGHT;
    public static float SETTING;

    // this method is called in ModEvents.ClientForgeEvents.onKeyInput
   public static void increaseSpeedWithWeight() {
            DRAW_WEIGHT++;
        if (DRAW_WEIGHT == 3){
            DRAW_WEIGHT = 0;
            SETTING = 20.0f;
        }
        else if (DRAW_WEIGHT == 2) {
           SETTING = 40.0f;
       }
       else if (DRAW_WEIGHT == 1) {
           SETTING = 30.0f;
       }
   }
    public static void addCustomItemProperties() {
//        makeBow(ModItems.PREDATOR_BOW.get());
        MinigunSpin(ModItems.MINIGUN.get());
    }
    private static void makeBow(Item item) {
        register(ModItems.PREDATOR_BOW.get(), new ResourceLocation("pull"), (stack, level, entity, integer) -> {
            if (entity == null) {
                return 0.0F;
            } else {
                return entity.getUseItem() != stack ? 0.0F : (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / SETTING;
            }
        });
        register(ModItems.PREDATOR_BOW.get(), new ResourceLocation("pulling"), (stack, level, entity, integer) -> {
            return entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F;
        });
    }
    private static void MinigunSpin(Item item) {
        register(ModItems.MINIGUN.get(), new ResourceLocation("animation_tick"), (stack, level, entity, integer) -> {
            if (entity == null) {
                return 0.0F;
            } else {
                float value = 0.0f;
                ItemStack itemStack = entity.getMainHandItem();
                if (itemStack.getItem() instanceof MinigunItem gun){
                    value = !itemStack.getOrCreateTag().getBoolean(MinigunItem.SPINNING_NBT_FLAG) ? 0.0F : gun.animationTick;
                }
                return value;
            }
        });
    }
}
