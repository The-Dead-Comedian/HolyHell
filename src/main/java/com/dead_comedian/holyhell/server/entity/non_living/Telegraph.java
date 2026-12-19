package com.dead_comedian.holyhell.server.entity.non_living;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;

public class Telegraph extends Entity {

    @Nullable
    private Mob mob;

    private int cooldown;

    public int getCooldown() {
        return cooldown;
    }

    // REPRESENTS WHETHER THE ENTITY IS USED NORMALLY (FALSE) OR IS SUMMONED FOR THE BOSSFIGHT INTRO TO REMOVE REDUNDANT ENTITIES
    private static final EntityDataAccessor<Boolean> FLAG = SynchedEntityData.defineId(Telegraph.class, EntityDataSerializers.BOOLEAN);


    public void setFlag(boolean flag) {
        this.entityData.set(FLAG, flag);
    }

    public boolean getFlag() {
        return this.entityData.get(FLAG);
    }

    public Telegraph(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }


    public Telegraph(EntityType<?> entityType, Level level, Mob mob, boolean flag) {
        super(entityType, level);
        this.setFlag(flag);
        this.mob = mob;
        cooldown = flag ? 100 : 20;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(FLAG, false);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {
    }

    @Override
    public void tick() {
        super.tick();
        if (cooldown >= 0) {
            cooldown--;
        } else {
            if (mob != null) {
                mob.moveTo(this.getX(), this.getFlag() ? 20 : this.getY(), this.getZ());
                level().addFreshEntity(mob);
                this.discard();
            }


        }

    }


}
