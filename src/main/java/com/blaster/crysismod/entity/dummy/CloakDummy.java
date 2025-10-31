package com.blaster.crysismod.entity.dummy;

import com.blaster.crysismod.block.custom.EntityHidingBushBlock;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeProvider;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class CloakDummy extends Mob {

    public static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(CloakDummy.class, EntityDataSerializers.INT);

    private final ArrayList<Mob> targetingMobs = new ArrayList<>();

    private int ownerVisibleTicks = 0;
    private boolean isOwnerVisible = false;

    public CloakDummy(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
        noPhysics = true;
        setNoGravity(true);
    }

    public CloakDummy(EntityType<? extends Mob> entityType, double x, double y, double z, Level level) {
        this(entityType, level);
        this.setPos(x, y, z);
    }

    public CloakDummy(EntityType<? extends Mob> entityType, LivingEntity entity, Level level) {
        this(entityType, entity.getX(), entity.getY(), entity.getZ(), level);
        this.setOwner(entity);
    }

    public static AttributeSupplier.Builder CreateAttributes() {
        return LivingEntity.createLivingAttributes().add(Attributes.MAX_HEALTH, 1.0).add(Attributes.FOLLOW_RANGE, 0.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(OWNER, -1);
    }

    public void becomeTargetOf(Mob mob){
        List<Player> nearByPlayers = level().getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(mob.getAttributeValue(Attributes.FOLLOW_RANGE)));
        boolean shouldDistractEnemy = nearByPlayers.size() == 1 && nearByPlayers.get(0) == getOwner() || nearByPlayers.size() == 0;
        if (shouldDistractEnemy) {
            mob.setTarget(this);
            if (!targetingMobs.contains(mob))
                targetingMobs.add(mob);
        }
    }

    @Override
    public void tick() {
        super.tick();

        LivingEntity owner = getOwner();

        for (Mob mob : targetingMobs) {
            if (mob.getTarget() != this) {
                mob.setTarget(this);
            }
        }
        // we don't need to keep around a dummy with no owner
        if (owner == null)
            this.discard();
        else
            // but if he lives then lets check if the owner still needs hiding.
            owner.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> {
            if (suitModeCapability.getMode() != SuitMode.CLOAK_ENGAGED && !(owner.level().getBlockState(new BlockPos(new Vec3i((int) owner.getEyePosition().x, (int) owner.getEyePosition().y, (int) owner.getEyePosition().z))).getBlock() instanceof EntityHidingBushBlock)){
                ownerVisibleTicks++;
                if (ownerVisibleTicks == 20)
                    isOwnerVisible = true;
            }
            if (isOwnerVisible) {
                for (Mob mob : targetingMobs) {
                    // how far away is the player?
                    double differenceX = mob.getX() - owner.getX();
                    double differenceY = mob.getY() - owner.getY();
                    double differenceZ = mob.getZ() - owner.getZ();
                    // as long as the player is close enough for the mob to see we want them to see him when he becomes visible
                    boolean isCloseEnoughToSeePlayer = differenceX < mob.getAttributeValue(Attributes.FOLLOW_RANGE) && differenceZ < mob.getAttributeValue(Attributes.FOLLOW_RANGE) && differenceY < mob.getAttributeValue(Attributes.FOLLOW_RANGE);
                    if (isCloseEnoughToSeePlayer && !(owner.level().getBlockState(new BlockPos(new Vec3i((int) owner.getEyePosition().x, (int) owner.getEyePosition().y, (int) owner.getEyePosition().z))).getBlock() instanceof EntityHidingBushBlock))
                        mob.setTarget(owner);
                }
                this.discard();
            }
        });
    }

    @Override
    public boolean isPickable() {
        return false;
    }
    @Override
    public boolean hurt(DamageSource source, float amount) {
        return false;
    }

    public LivingEntity getOwner() {
        Entity entity = level().getEntity(this.entityData.get(OWNER));
        if (entity instanceof LivingEntity livingEntity)
            return livingEntity;
        return null;
    }

    public void setOwner(LivingEntity owner) {
        this.entityData.set(OWNER, owner.getId());
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this);
    }
}
