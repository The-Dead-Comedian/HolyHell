package com.dead_comedian.holyhell.server.entity.non_living;

import com.dead_comedian.holyhell.server.entity.AllSeerEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LightBeamEntity extends Entity {
    public AllSeerEntity creator;

    private int startCooldown = this.getFlag() ? 0 : 30;

    // REPRESENTS WHETHER THE ENTITY IS USED NORMALLY (FALSE) OR IS SUMMONED FOR THE BOSSFIGHT INTRO TO REMOVE REDUNDANT ENTITIES
    private static final EntityDataAccessor<Boolean> FLAG = SynchedEntityData.defineId(LightBeamEntity.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Optional<UUID>> UUID = SynchedEntityData.defineId(LightBeamEntity.class, EntityDataSerializers.OPTIONAL_UUID);

    public void setFlag(boolean flag) {
        this.entityData.set(FLAG, flag);
    }

    public boolean getFlag() {
        return this.entityData.get(FLAG);
    }

    public void setUuid(Optional<UUID> uuid) {
        this.entityData.set(UUID, uuid);
    }

    public Optional<UUID> getUUId() {
        return this.entityData.get(UUID);
    }


    public LightBeamEntity(EntityType<? extends Entity> entityType, Level level) {
        super(entityType, level);
    }

    public LightBeamEntity(EntityType<? extends Entity> entityType, Level level, AllSeerEntity creator, boolean flag) {
        super(entityType, level);
        this.setFlag(flag);
        this.setUuid(Optional.of(creator.getUUID()));
        this.creator = creator;
        this.noPhysics = false;
    }

    @Override
    public void defineSynchedData(SynchedEntityData.Builder builder) {

        builder.define(FLAG, false);
        builder.define(UUID, Optional.empty());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {

    }

    @Override
    public boolean isNoGravity() {
        return !this.getFlag();
    }

    @Override
    public void tick() {
        super.tick();

        if (startCooldown-- <= 0) {

            this.setPos(this.getX() + this.getDeltaMovement().x, this.getY() + this.getDeltaMovement().y, this.getZ() + this.getDeltaMovement().z);

            if (this.level().isClientSide) return;

            if (this.tickCount > 100) {
                this.discard();
                return;
            }


            AABB aabb = new AABB(this.getX() - 1, this.getY() - 1, this.getZ() - 1, this.getX() + 1, this.getY() + 7, this.getZ() + 1);
            List<Entity> list = this.level().getEntities(this, aabb, (entity) -> !(entity instanceof AllSeerEntity));

            for (Entity entity : list) {
                if (entity instanceof Player livingEntity) {
                    if (livingEntity.getBoundingBox().intersects(this.getBoundingBox())) {
                        livingEntity.hurt(this.level().damageSources().indirectMagic(this, creator), 10);
                        this.discard();
                    }
                }
            }

        }
    }
}
