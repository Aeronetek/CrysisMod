package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.client.render.item.ShotgunRenderer;
import com.blaster.crysismod.entity.projectile.AbstractModProjectile;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IModeSwitchable;
import com.blaster.crysismod.item.interfaces.IRenderable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Random;
import java.util.function.Consumer;


public class ShotgunItem extends GunItem implements IModeSwitchable, IRenderable {
    public int spread = 10, spreadOrigin = -10;

    Random random = new Random();

    public ShotgunItem(GunProperties properties) {
        super(properties);
    }


    public void switchMode(ItemStack stack, Player player) {
        if (spread == 10) {
            spreadOrigin = -5;
            spread = 5;
        }
        else {
            spreadOrigin = -10;
            spread = 10;
        }
    }

    public boolean highSpread = spread == 5, lowSpread = spread == 10;

    @Override
    public void shoot(LivingEntity entity, Level level) {
        if (!level.isClientSide) {
            for (int i = 0; i < 10; i++) {
                AbstractModProjectile bullet = createAmmo(level, entity);
                bullet = getProjectileType(bullet);
                bullet.shootFromRotation(entity, entity.getXRot() + random.nextInt(spreadOrigin, spread), entity.getYRot() + random.nextInt(spreadOrigin, spread), 0.0F, getProjectileSpeed() * 3.0F, 1.0F);
                bullet.setKnockback(0.5f);
                bullet.setBaseDamage(getGunDamage());
                if (critShot) {
                    bullet.setCritAmmo(true);
                    setCritShot(false);
                    bullet.setCritDamage(getCritDamage());
                }
                level.addFreshEntity(bullet);
            }
        }
    }

    @Override
    public void initializeRenderer(Consumer<ICustomRenderer> consumer) {
        consumer.accept(new ICustomRenderer() {
            final ShotgunRenderer renderer = new ShotgunRenderer();
            @Override
            public @NotNull CustomItemRenderer getCustomRenderer() {
                return renderer;
            }
        });
    }
}
