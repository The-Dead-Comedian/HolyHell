package com.dead_comedian.holyhell.server.entity.non_living;

import com.dead_comedian.holyhell.server.registries.HolyHellItems;
import com.dead_comedian.holyhell.server.registries.HolyHellParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class Grail extends LivingEntity {

    public Grail(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 1)
                .add(Attributes.FOLLOW_RANGE, 25);
    }

    @Override
    public boolean mayInteract(Level level, BlockPos pos) {
        return true;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void knockback(double strength, double x, double z) {
    }

    @Override
    protected boolean updateInWaterStateAndDoFluidPushing() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() instanceof Player entity) {
            entity.addItem(new ItemStack(HolyHellItems.HOLY_GRAIL.get()));
            createParticleBall(1, 2, this.getX(), this.getY()+1, this.getZ());
            this.discard();
        }
        return super.hurt(source, amount);
    }

    public void createParticleBall(double speed, int radius, double x, double y, double z) {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;

        int count = 8 * radius;
        for (int n = 0; n < count; n++) {
            double dx = serverLevel.random.nextGaussian();
            double dy = serverLevel.random.nextGaussian();
            double dz = serverLevel.random.nextGaussian();
            double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (len < 1.0E-4) continue;

            double s = speed * (0.6 + serverLevel.random.nextDouble() * 0.4);
            serverLevel.sendParticles(HolyHellParticles.FIREBALL_IMPACT.get(),
                    x, y, z, 0, dx / len * s, dy / len * s, dz / len * s, 1.0);
        }
    }

    @Override
    public Iterable<ItemStack> getArmorSlots() {
        return null;
    }

    @Override
    public ItemStack getItemBySlot(EquipmentSlot equipmentSlot) {
        return new ItemStack(HolyHellItems.HOLY_GRAIL.get());
    }

    @Override
    public void setItemSlot(EquipmentSlot equipmentSlot, ItemStack itemStack) {

    }

    @Override
    public HumanoidArm getMainArm() {
        return null;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
    }

}
