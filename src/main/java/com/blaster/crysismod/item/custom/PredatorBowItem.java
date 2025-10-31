package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.client.render.item.PredatorBowRenderer;
import com.blaster.crysismod.item.ModItemProperties;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.item.PredatorProjectileWeaponItem;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IModeSwitchable;
import com.blaster.crysismod.item.interfaces.IRenderable;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.ItemSwitchModeC2SPacket;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class PredatorBowItem extends PredatorProjectileWeaponItem implements Vanishable, IRenderable, IModeSwitchable {
    public static final float[] MAX_POWERS_BY_DRAW_WEIGHT = {
            2.0F,
            2.8F,
            3.9F,
    };

    public static final float[] TICKS_TO_WAIT_BY_DRAW_WEIGHT = {
            25,
            30,
            40,
    };

    public PredatorBowItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Level level, List<Component> components, @NotNull TooltipFlag flag) {
        components.add(Component.literal("Draw Weight: "+ this.getDrawWeight(stack)).withStyle(ChatFormatting.YELLOW));

        super.appendHoverText(stack, level, components, flag);
    }
    @Override
    public int getUseDuration(@NotNull ItemStack stack) {
        return 72000;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand interactionHand ) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        boolean noAmmo = !getPredatorProjectile(player, itemstack).isEmpty();

        if (!player.getAbilities().instabuild && !noAmmo) {
            return InteractionResultHolder.fail(itemstack);
        } else {
            player.startUsingItem(interactionHand);
            return InteractionResultHolder.consume(itemstack);
        }
    }

    @Override
    public void releaseUsing(@NotNull ItemStack bowStack, @NotNull Level level, @NotNull LivingEntity entity, int timeLeft) {
        if (entity instanceof Player player) {
            @SuppressWarnings("deprecation")
			boolean flag = player.getAbilities().instabuild || EnchantmentHelper.getItemEnchantmentLevel(Enchantments.INFINITY_ARROWS, bowStack) > 0;
            ItemStack arrowStack = player.getProjectile(bowStack);

            int timeSpent = this.getUseDuration(bowStack) - timeLeft;
            timeSpent = net.minecraftforge.event.ForgeEventFactory.onArrowLoose(bowStack, level, player, timeSpent, !arrowStack.isEmpty() || flag);
            if (timeSpent < 0) return;

            if (!arrowStack.isEmpty() || flag) {
                if (arrowStack.isEmpty()) {
                    arrowStack = new ItemStack(ModItems.CARBON_IMPACT_ARROW.get());
                }

                float power = getPowerForTime(bowStack, timeSpent);
                CrysisMod.LOGGER.debug("Power is %.2f, Time is %d, Draw weight is %d, on the %s side".formatted(power, timeSpent, getDrawWeight(bowStack), level.isClientSide ? "Client" : "Server"));

                if (!((double) power < 0.1D)) {
                    boolean isCreativeOrInfinite = player.getAbilities().instabuild || (arrowStack.getItem() instanceof ArrowItem && ((ArrowItem)arrowStack.getItem()).isInfinite(arrowStack, bowStack, player));

                    if (!level.isClientSide) {
                        ArrowItem arrowitem = arrowStack.getItem() instanceof ArrowItem item ? item : (ArrowItem) ModItems.CARBON_IMPACT_ARROW.get();
                        AbstractArrow abstractarrow = arrowitem.createArrow(level, arrowStack, player);
                        abstractarrow = customArrow(abstractarrow);
                        abstractarrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, power * 3.0F, 1.0F);
                        if (power == 1.0F) {
                            abstractarrow.setCritArrow(true);
                        }

                        bowStack.hurtAndBreak(1, player, (player1) -> {
                            player1.broadcastBreakEvent(player.getUsedItemHand());
                        });
                        if (isCreativeOrInfinite || player.getAbilities().instabuild ){
                            abstractarrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                        }

                        level.addFreshEntity(abstractarrow);
                    }

                    level.playSound((Player) null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 1.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + power * 0.5F);
                    if (!isCreativeOrInfinite && !player.getAbilities().instabuild) {
                        arrowStack.shrink(1);
                        if (arrowStack.isEmpty()) {
                            player.getInventory().removeItem(arrowStack);
                        }
                    }

                    player.awardStat(Stats.ITEM_USED.get(this));
                }
            }
        }
    }

    // getPowerForTime is modified to change equations with the MODE integer's value
    public float getPowerForTime(ItemStack stack, int timeSpent) {
        final int drawWeight = getDrawWeight(stack);
        final float maxPower = 2.0f * (drawWeight + 1);

        float power = (float) timeSpent / (40.0F - (5 * drawWeight));
        power = (power * power + power * 2.0F) / 0.8F;

        if (power > maxPower) {
            power = maxPower;
        }

        return power;
    }

    public ItemStack getPredatorProjectile(Player player, ItemStack stack) {
        if (!(stack.getItem() instanceof PredatorProjectileWeaponItem)) {
            return ItemStack.EMPTY;
        } else {
            Predicate<ItemStack> predicate = ((PredatorProjectileWeaponItem) stack.getItem()).getSupportedHeldProjectiles();
            ItemStack itemstack = PredatorProjectileWeaponItem.getHeldProjectile(player, predicate);
            if (itemstack.isEmpty()) {
                predicate = ((PredatorProjectileWeaponItem) stack.getItem()).getAllSupportedProjectiles();

                for (int i = 0; i < player.getInventory().getContainerSize(); ++i) {
                    ItemStack itemStack1 = player.getInventory().getItem(i);
                    if (predicate.test(itemStack1)) {
                        return itemStack1;
                    }
                }

            }
            return itemstack;
        }
    }

    public int getDrawWeight(ItemStack stack) {
        return stack.getOrCreateTag().getInt("DrawWeight");
    }
    public void setDrawWeight(int drawWeight, ItemStack stack) {
        stack.getOrCreateTag().putInt("DrawWeight", drawWeight);
    }

    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return super.getAllSupportedProjectiles();
    }
    @Override
    public int getDefaultProjectileRange() {
        return 15;
    }

    public AbstractArrow customArrow(AbstractArrow arrow) {
        return arrow;
    }

    @Override
    public void initializeRenderer(Consumer<ICustomRenderer> consumer) {
        consumer.accept(new ICustomRenderer() {
            private final CustomItemRenderer itemRenderer = new PredatorBowRenderer();

            @Override
            @NotNull
            public CustomItemRenderer getCustomRenderer() {
                return itemRenderer;
            }
        });
    }

    @Override
    public void switchMode(ItemStack stack, Player player) {
        int drawWeight = this.getDrawWeight(stack); {
            drawWeight++;
            if (drawWeight == 3) {
                drawWeight = 0;
            }
            player.displayClientMessage(Component.literal("Predator Bow draw weight is now: " + drawWeight).withStyle(ChatFormatting.AQUA), true);

            this.setDrawWeight(drawWeight, stack);
        }
    }
}



