package com.blaster.crysismod.item.interfaces;

import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.utilities.IdDistributor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;

public interface ICustomRenderer {

    static final HashMap<Long, Object> RENDERABLE_DATA_CACHE = new HashMap<>();
    static final IdDistributor ID_DISTRIBUTOR = new IdDistributor(1);

    @NotNull CustomItemRenderer getCustomRenderer();

    // called from GunEvents.EquipGun();
    static void Init(ItemStack stack, IRenderable renderable) {
        CompoundTag tag = stack.getOrCreateTag(); {
            long id = ID_DISTRIBUTOR.generate();
            tag.putLong("ICustomRenderer", id);
            renderable.initializeRenderer((data) -> RENDERABLE_DATA_CACHE.put(id, data));
        }
    }

    // called from GunEvents.ShootFromClient();
    // called from GunEvents.PlayerTick();
    // called from ItemRendererMixin.render();
    // called from ItemRendererMixin.render();
    static ICustomRenderer Get(ItemStack stack) {
        if (stack.getItem() instanceof IRenderable) {
            CompoundTag tag = stack.getOrCreateTag();

            long id = tag.getLong("ICustomRenderer"); {
                if (id == 0)
                    return null;
            }

            return (ICustomRenderer) RENDERABLE_DATA_CACHE.get(id);
        }
        return null;
    }
}
