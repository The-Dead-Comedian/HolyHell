package com.dead_comedian.holyhell.server.entity.non_living;

import com.dead_comedian.holyhell.server.entity.AllSeerEntity;
import com.dead_comedian.holyhell.server.registries.HolyHellItems;
import com.dead_comedian.holyhell.server.registries.HolyHellParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class Fireball extends AbstractArrow {
    public Fireball(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(HolyHellItems.HOLY_TEAR.get());
    }

    @Override
    public void tick() {
        super.tick();
        for (int i = 0; i < 100; i++) {
            BlockPos pos = this.blockPosition().below(i);
            if (!level().getBlockState(pos).is(BlockTags.AIR)) {
                this.level().addParticle(HolyHellParticles.FIREBALL_TELEGRAPH.get(), pos.getX(), pos.getCenter().y + 1, pos.getZ(), 0, 0, 0);
                break;
            }
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        BlockPos pos = this.blockPosition();

        createParticleBall(1, 1, pos.getCenter().x, pos.getCenter().y + 1, pos.getCenter().z);
        this.discard();
    }

    @Override
    protected void onInsideBlock(BlockState state) {
        super.onInsideBlock(state);
        if (!state.is(BlockTags.AIR)) {
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {

        BlockPos pos = this.blockPosition();
        if (!(result.getEntity() instanceof AllSeerEntity)) {
            result.getEntity().hurt(level().damageSources().inFire(), 10f);
            createParticleBall(1, 1, pos.getCenter().x, pos.getCenter().y + 1, pos.getCenter().z);
            this.discard();
        }
    }

    @Override
    protected double getDefaultGravity() {
        return super.getDefaultGravity() / 3;
    }

    public void createParticleBall(double speed, int radius, double x, double y, double z) {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;

        int count = 5 * radius;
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

}
