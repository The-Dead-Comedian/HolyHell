package com.dead_comedian.holyhell.server.entity.ai.task.seer;

import com.dead_comedian.holyhell.server.entity.AllSeerEntity;
import com.dead_comedian.holyhell.server.entity.non_living.JudgementSpearEntity;
import com.dead_comedian.holyhell.server.registries.HolyHellAttachments;
import com.dead_comedian.holyhell.server.registries.HolyHellEntities;
import com.dead_comedian.holyhell.server.registries.HolyHellMemoryModules;
import com.google.common.collect.ImmutableMap;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class SpearAttack extends Behavior<AllSeerEntity> {
    public SpearAttack() {
        super(ImmutableMap.of(HolyHellMemoryModules.ATTACK_INDEX.get(), MemoryStatus.VALUE_PRESENT,
                HolyHellMemoryModules.ENERGY.get(), MemoryStatus.VALUE_PRESENT,
                MemoryModuleType.NEAREST_PLAYERS, MemoryStatus.VALUE_PRESENT), 280);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, AllSeerEntity owner) {

        return owner.getBrain().getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).isPresent() &&
                owner.getBrain().getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).get() == 2 && owner.isViolent();
    }

    int cooldown = 0;

    @Override
    protected boolean canStillUse(ServerLevel level, AllSeerEntity entity, long gameTime) {
        return entity.isViolent();
    }

    boolean a = true;

    @Override
    protected void tick(ServerLevel level, AllSeerEntity owner, long gameTime) {
        super.tick(level, owner, gameTime);

        Brain<AllSeerEntity> brain = owner.getBrain();
        if (brain.getMemory(MemoryModuleType.NEAREST_PLAYERS).isPresent()) {
            List<Player> players = brain.getMemory(MemoryModuleType.NEAREST_PLAYERS).get();

            for (Player player : players) {
                int direction = level.random.nextInt(1, 5);

                if (cooldown <= 0) {

                    BlockPos position = player.blockPosition().above();

                    switch (direction) {
                        case 1:
                            JudgementSpearEntity judgementSpearEntity =
                                    new JudgementSpearEntity(HolyHellEntities.JUDGEMENT_SPEAR.get(), level);
                            judgementSpearEntity.moveTo(
                                    position.getX() + 7,
                                    position.getY(),
                                    position.getZ(),
                                    0,
                                    90
                            );
                            judgementSpearEntity.lookAt(EntityAnchorArgument.Anchor.EYES, player.position().add(0, 2, 0));
                            level.addFreshEntity(judgementSpearEntity);

                            judgementSpearEntity.setDeltaMovement(-Math.clamp(0.25 * owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).get(), 0.25, 0.6), 0, 0);
                            ProjectileUtil.rotateTowardsMovement(judgementSpearEntity, 1F);
                            break;

                        case 2:

                            JudgementSpearEntity judgementSpearEntity1 =
                                    new JudgementSpearEntity(HolyHellEntities.JUDGEMENT_SPEAR.get(), level);
                            judgementSpearEntity1.moveTo(
                                    position.getX(),
                                    position.getY(),
                                    position.getZ() + 7,
                                    0,
                                    0
                            );
                            judgementSpearEntity1.lookAt(EntityAnchorArgument.Anchor.EYES, player.position().add(0, 2, 0));
                            level.addFreshEntity(judgementSpearEntity1);

                            judgementSpearEntity1.setDeltaMovement(0, 0, -Math.clamp(0.25 * owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).get(), 0.25, 0.6));
                            ProjectileUtil.rotateTowardsMovement(judgementSpearEntity1, 1F);
                            break;

                        case 3:

                            JudgementSpearEntity judgementSpearEntity2 =
                                    new JudgementSpearEntity(HolyHellEntities.JUDGEMENT_SPEAR.get(), level);
                            judgementSpearEntity2.moveTo(
                                    position.getX() - 7,
                                    position.getY(),
                                    position.getZ(),
                                    0,
                                    0
                            );
                            judgementSpearEntity2.lookAt(EntityAnchorArgument.Anchor.EYES, player.position().add(0, 2, 0));
                            level.addFreshEntity(judgementSpearEntity2);

                            judgementSpearEntity2.setDeltaMovement(Math.clamp(0.25 * owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).get(), 0.25, 0.6), 0, 0);
                            ProjectileUtil.rotateTowardsMovement(judgementSpearEntity2, 1F);
                            break;

                        case 4:

                            JudgementSpearEntity judgementSpearEntity3 =
                                    new JudgementSpearEntity(HolyHellEntities.JUDGEMENT_SPEAR.get(), level);
                            judgementSpearEntity3.moveTo(
                                    position.getX(),
                                    position.getY(),
                                    position.getZ() - 7,
                                    0,
                                    -90
                            );

                            level.addFreshEntity(judgementSpearEntity3);
                            judgementSpearEntity3.lookAt(EntityAnchorArgument.Anchor.EYES, player.position().add(0, 2, 0));

                            judgementSpearEntity3.setDeltaMovement(0, 0, Math.clamp(0.25 * owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).get(), 0.25, 0.6));
                            ProjectileUtil.rotateTowardsMovement(judgementSpearEntity3, 1F);
                            break;

                    }


                    cooldown = 40 / owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).get();
                } else {
                    cooldown--;
                }

            }
        }
    }

    @Override
    protected void stop(ServerLevel level, AllSeerEntity entity, long gameTime) {
        super.stop(level, entity, gameTime);

        Brain<AllSeerEntity> brain = entity.getBrain();
        if (brain.getMemory(MemoryModuleType.NEAREST_PLAYERS).isPresent()) {
            List<Player> players = brain.getMemory(MemoryModuleType.NEAREST_PLAYERS).get();

            for (Player player : players) {
                player.setData(HolyHellAttachments.SHIELD_UUID.get(), "");
            }
        }
        if (brain.getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).isPresent() &&
                brain.getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).get() == 2) {

            brain.eraseMemory(HolyHellMemoryModules.ATTACK_INDEX.get());


        }
    }


    @Override
    protected void start(ServerLevel level, AllSeerEntity entity, long gameTime) {
        super.start(level, entity, gameTime);

        Brain<AllSeerEntity> brain = entity.getBrain();
        if (brain.getMemory(HolyHellMemoryModules.ENERGY.get()).isPresent()) {
            a = true;
            int i = brain.getMemory(HolyHellMemoryModules.ENERGY.get()).get() - 1;
            brain.setMemory(HolyHellMemoryModules.ENERGY.get(), i);
        }
    }
}
