package com.blaster.crysismod.entity.dummy;

import com.blaster.crysismod.damagesource.ModDamageSources;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class AirStompEntity extends Entity {

    private static final EntityDataAccessor<Float> SIZE = SynchedEntityData.defineId(AirStompEntity.class, EntityDataSerializers.FLOAT);
    private int life;
    private final int maxLife;
    private final ArrayList<Entity> hurtEntities = new ArrayList<>();
    private Player owner;

    public AirStompEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.maxLife = 5;
    }

    public AirStompEntity(EntityType<?> type, Level level, Player owner) {
        this(type, level);
        BlockPos pos = owner.getOnPos();
        this.setPos(Vec3.atBottomCenterOf(pos.above()).add(0, 0.2, 0));
        this.owner = owner;
    }

    @Override
    public void tick() {
        super.tick();
        if (owner == null)
            return;

        life++;
        setSize(getSize()+2.0f);

        List<Entity> list = level().getEntities(this, this.getBoundingBox().inflate(getSize(), 2, getSize()));
        Nanosuit suit = NanosuitUtilities.GetNanosuit(owner);
        if (suit != null) {
            for (Entity entity : list) {
                if (canHurtEntity(entity)) {
                    hurtEntities.add(entity);
                    entity.hurt(ModDamageSources.AIR_STOMP(this, owner), ((suit.getStrengthDamage() * 0.5f) - (getSize() * 0.2f)));
                    entity.push(Math.abs((this.getX() - entity.getX()) / this.distanceTo(entity)), Math.abs((this.getY() - entity.getY()) / this.distanceTo(entity)), Math.abs((this.getZ() - entity.getZ()) / this.distanceTo(entity)));
                }
            }
        }
        if (life >= maxLife)
            discard();
    }

    private boolean canHurtEntity(Entity entity) {
        if (entity == owner){
            return false;
        } else if (entity instanceof ExperienceOrb)
            return false;
        else if (entity instanceof ItemEntity)
            return false;
        for (Entity hurtEntity : hurtEntities){
            if (entity == hurtEntity)
                return false;
        }
        return true;
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(SIZE, 0f);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {

    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this);
    }

    public float getSize() {
        if (!entityData.isEmpty())
            return entityData.get(SIZE);
        else return 0;
    }
    public void setSize(float size) {
        entityData.set(SIZE, size);
    }
}
