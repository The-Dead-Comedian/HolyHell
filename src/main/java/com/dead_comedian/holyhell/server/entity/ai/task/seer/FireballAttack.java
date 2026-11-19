package com.dead_comedian.holyhell.server.entity.ai.task.seer;

import com.dead_comedian.holyhell.server.entity.AllSeerEntity;
import com.dead_comedian.holyhell.server.entity.non_living.Fireball;
import com.dead_comedian.holyhell.server.entity.non_living.JudgementSpearEntity;
import com.dead_comedian.holyhell.server.registries.HolyHellEntities;
import com.dead_comedian.holyhell.server.registries.HolyHellMemoryModules;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;

public class FireballAttack extends Behavior<AllSeerEntity> {
    public FireballAttack() {
        super(ImmutableMap.of(HolyHellMemoryModules.ATTACK_INDEX.get(), MemoryStatus.VALUE_PRESENT,
                HolyHellMemoryModules.ENERGY.get(), MemoryStatus.VALUE_PRESENT));
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, AllSeerEntity owner) {

        return owner.getBrain().getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).isPresent() &&
                owner.getBrain().getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).get() == 3 && owner.isViolent();
    }

    @Override
    protected boolean canStillUse(ServerLevel level, AllSeerEntity entity, long gameTime) {
        return entity.isViolent();
    }

    boolean a = true;

    @Override
    protected void tick(ServerLevel level, AllSeerEntity owner, long gameTime) {
        super.tick(level, owner, gameTime);

        if (a) {
            for (int i = 0; i < 35; i++) {


                for (int j = 0; j < 35; j++) {
                    int m = level.random.nextIntBetweenInclusive(1, 5);
                    if (m == 1) {
                        if ((i % 4 == 2 && j % 4 == 2) || (i % 4 == 3 && j % 4 == 3) ||
                                (i % 4 == 2 && j % 4 == 3) || (i % 4 == 3 && j % 4 == 2)) {
                            BlockPos pos = BlockPos.containing(owner.blockPosition().south(i - 20).east(j - 20).getBottomCenter());
                            Fireball leftProjectile =
                                    new Fireball(HolyHellEntities.FIREBALL.get(), level);
                            leftProjectile.moveTo(
                                    pos.getX(),
                                    pos.above(11).getY(),
                                    pos.getZ(),
                                    0,
                                    0
                            );


                            level.addFreshEntity(leftProjectile);
                        }
                    } else if (m == 2) {
                        BlockPos pos = owner.blockPosition().south(i - 20).east(j - 20);
                        Fireball leftProjectile =
                                new Fireball(HolyHellEntities.FIREBALL.get(), level);
                        leftProjectile.moveTo(
                                pos.getX(),
                                pos.above(11).getY(),
                                pos.getZ(),
                                0,
                                0
                        );

                        level.addFreshEntity(leftProjectile);

                    }
                }
            }
        }
        a = false;

    }

    @Override
    protected void stop(ServerLevel level, AllSeerEntity entity, long gameTime) {
        super.stop(level, entity, gameTime);

        Brain<AllSeerEntity> brain = entity.getBrain();

        if (brain.getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).isPresent() &&
                brain.getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).get() == 3) {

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
