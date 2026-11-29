package com.dead_comedian.holyhell.server.entity.non_living;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public class Telegraph extends Entity {

    private Mob mob;
    private int cooldown = 20;

    public Telegraph(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    public Telegraph(EntityType<?> entityType, Level level, Mob mob) {
        super(entityType, level);
        this.mob = mob;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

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
                mob.moveTo(this.getX(), this.getY(), this.getZ());
                level().addFreshEntity(mob);
                this.discard();
            }

        }

    }


}
