package com.dead_comedian.holyhell.server.entity;

import com.dead_comedian.holyhell.server.entity.ai.AllSeerAi;
import com.dead_comedian.holyhell.server.entity.non_living.AngelProjectileEntity;
import com.dead_comedian.holyhell.server.entity.non_living.Grail;
import com.dead_comedian.holyhell.server.entity.non_living.LightArrowEntity;
import com.dead_comedian.holyhell.server.entity.non_living.LightBeamEntity;
import com.dead_comedian.holyhell.server.registries.*;
import com.mojang.serialization.Dynamic;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.DebugPackets;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class AllSeerEntity extends Monster {


    private static final EntityDataAccessor<Boolean> VIOLENT =
            SynchedEntityData.defineId(AllSeerEntity.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Float> SHIELD =
            SynchedEntityData.defineId(AllSeerEntity.class, EntityDataSerializers.FLOAT);


    private int shieldRechargeTimer = 200;

    public void setViolent(boolean attacking) {
        this.entityData.set(VIOLENT, attacking);
    }

    public boolean isViolent() {
        return this.entityData.get(VIOLENT);
    }

    public void setShield(float shield) {
        this.entityData.set(SHIELD, shield);
    }

    public float getShield() {
        return this.entityData.get(SHIELD);
    }


    private ServerBossEvent bossEvent = new ServerBossEvent(Component.translatable("boss.holyhell.all_seer"), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_6);

    public AllSeerEntity(EntityType<? extends Monster> type, Level world) {
        super(type, world);
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }

    @Override
    public boolean requiresCustomPersistence() {
        return super.requiresCustomPersistence();
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }


    @Override
    protected void sendDebugPackets() {
        super.sendDebugPackets();
        DebugPackets.sendEntityBrain(this);
    }

    @Override
    protected void customServerAiStep() {
        this.level().getProfiler().push("seerBrain");
        ((Brain<AllSeerEntity>) this.brain).tick((ServerLevel) this.level(), this);
        this.level().getProfiler().pop();
        this.level().getProfiler().push("seerActivityUpdate");
        AllSeerAi.updateActivity(this);
        this.level().getProfiler().pop();

        super.customServerAiStep();
    }

    @Override
    public void tick() {
        super.tick();

        if (getShield() <= 0) {
            if (shieldRechargeTimer >= 0) {
                shieldRechargeTimer--;
            } else {
                shieldRechargeTimer = 200;
                setShield(400);
            }
        }
    }

    @Override
    public void kill() {
        this.level().setData(HolyHellAttachments.HAS_BOSS.get(), false);
        super.kill();
    }

    @Override
    public void die(DamageSource damageSource) {
        this.level().setData(HolyHellAttachments.HAS_BOSS.get(), false);
        super.die(damageSource);
    }

    @Override
    protected Brain<?> makeBrain(Dynamic<?> dynamic) {
        return AllSeerAi.makeBrain(this.brainProvider().makeBrain(dynamic));
    }

    @Override
    protected Brain.Provider<AllSeerEntity> brainProvider() {
        return Brain.provider(AllSeerAi.MEMORY_MODULES, AllSeerAi.SENSORS);
    }

    @Override
    public Brain<AllSeerEntity> getBrain() {
        return (Brain<AllSeerEntity>) super.getBrain();
    }


    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VIOLENT, false);
        builder.define(SHIELD, 400f);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (player.getItemInHand(hand).isEmpty() && !isViolent()) {
            if (!player.level().isClientSide()) {

//                player.addItem(new ItemStack(HolyHellItems.HOLY_GRAIL.get(), 1));
                ServerLevel targetLevel = player.level().getServer().getLevel(Level.END);
                if (targetLevel != null) {
                    Grail grail = new Grail(HolyHellEntities.GRAIL.get(), level());
                    switch (level().getRandom().nextIntBetweenInclusive(1, 12) % 4) {
                        case 0:
                            player.teleportTo((ServerLevel) level(), 284, 12, 292, Set.of(), 45, 0);
                            grail.moveTo(282, 12, 294);

                            level().addFreshEntity(grail);
                            break;
                        case 1:
                            player.teleportTo((ServerLevel) level(), 284, 12, 331, Set.of(), 135, 0);
                            grail.moveTo(282, 12, 329);

                            level().addFreshEntity(grail);
                            break;
                        case 2:
                            player.teleportTo((ServerLevel) level(), 245, 12, 331, Set.of(), -135, 0);
                            grail.moveTo(247, 12, 329);

                            level().addFreshEntity(grail);
                            break;
                        case 3:
                            player.teleportTo((ServerLevel) level(), 245, 12, 292, Set.of(), -45, 0);

                            grail.moveTo(247, 12, 294);

                            level().addFreshEntity(grail);
                            break;
                    }
                }

            }
        }
        if (player.getItemInHand(hand).is(Items.BARRIER)) {
            setViolent(true);
        }
        if (player.getItemInHand(hand).is(Items.SUGAR)) {
            this.getBrain().setMemory(HolyHellMemoryModules.ENERGY.get(), 10);
        }


        return super.mobInteract(player, hand);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("isViolent", this.isViolent());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        setViolent(compound.getBoolean("isViolent"));
    }

    @Override
    public void knockback(double strength, double x, double z) {

    }

    @Override
    protected float getKnockback(Entity attacker, DamageSource damageSource) {
        return 0;
    }

    @Override
    public float getScale() {
        return isViolent() ? 3f : 1.5f;
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return !isViolent();
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean isPushedByFluid(FluidType type) {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {


        boolean creative = source.getEntity() instanceof Player p && p.isCreative();

        if (!creative && source.getEntity() != null) {
            if (getShield() <= 0 && source.getEntity() instanceof Player) {
                return true;
            }
            if (getShield() > 0 && source.getEntity().getType().is(HolyHellTags.Entities.ANGELS)) {
                this.setShield(this.getShield() - amount);
                return false;
            }
        } else {
            this.setShield(this.getShield() - amount);
            return super.hurt(source, amount);
        }


        boolean result = source.getEntity() instanceof Player;

        if (result && !this.level().isClientSide && (creative || getShield() <= 0)) {
            this.level().getEntitiesOfClass(LightArrowEntity.class,
                            this.getBoundingBox().inflate(40),
                            a -> a.isAlive() && a.getSagnant())
                    .stream()
                    .forEach(Entity::discard);
        }
        return result;
    }


    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createLivingAttributes()
                .add(HolyhellAttributes.MAX_SEER_SHIELD, 400)
                .add(Attributes.MAX_HEALTH, 400)
                .add(Attributes.MOVEMENT_SPEED, 0.2f)
                .add(Attributes.ARMOR, 1.3f)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 100);
    }

    @Override
    public void startSeenByPlayer(ServerPlayer serverPlayer) {
        super.startSeenByPlayer(serverPlayer);
        this.bossEvent.addPlayer(serverPlayer);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer serverPlayer) {
        super.stopSeenByPlayer(serverPlayer);
        this.bossEvent.removePlayer(serverPlayer);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());

    }

}