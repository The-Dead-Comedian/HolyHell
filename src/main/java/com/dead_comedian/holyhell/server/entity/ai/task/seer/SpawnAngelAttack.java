package com.dead_comedian.holyhell.server.entity.ai.task.seer;

import com.dead_comedian.holyhell.server.entity.AllSeerEntity;
import com.dead_comedian.holyhell.server.helper.WaveSpawner;
import com.dead_comedian.holyhell.server.registries.HolyHellMemoryModules;
import com.google.common.collect.ImmutableMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;

import java.util.ArrayList;
import java.util.List;

public class SpawnAngelAttack extends Behavior<AllSeerEntity> {
    public SpawnAngelAttack() {
        super(ImmutableMap.of(HolyHellMemoryModules.ENERGY.get(), MemoryStatus.VALUE_PRESENT), Integer.MAX_VALUE);
    }

    private List<Entity> mobs;
    //idk why i made it like that it would make more sense to start as false, but im too lazy to fix the logic now
    private boolean hasntSpawnedMobs = true;

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, AllSeerEntity owner) {

        return owner.getBrain().getMemory(HolyHellMemoryModules.ENERGY.get()).isPresent() &&
                owner.getBrain().getMemory(HolyHellMemoryModules.ENERGY.get()).get() == 0 &&
                owner.isViolent();
    }


    @Override
    protected void start(ServerLevel level, AllSeerEntity entity, long gameTime) {
        super.start(level, entity, gameTime);
        //make sure noo other attacks start until this is done. Gets removed on Stop
        mobs = new ArrayList<>();
        hasntSpawnedMobs = true;
        entity.getBrain().setMemory(HolyHellMemoryModules.ATTACK_INDEX.get(), 100);
    }

    @Override
    protected boolean canStillUse(ServerLevel level, AllSeerEntity entity, long gameTime) {
        //mobs have been spawned but the list is empty
        return !(mobs.isEmpty() && !hasntSpawnedMobs) && entity.isViolent();
    }


    @Override
    protected void tick(ServerLevel level, AllSeerEntity owner, long gameTime) {
        super.tick(level, owner, gameTime);

        if (owner.blockPosition().getY() > 14) {
            owner.moveTo(owner.blockPosition().getX(), owner.blockPosition().getY() - 1, owner.blockPosition().getZ());
        }

        if (owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).isPresent()) {
            if (hasntSpawnedMobs) {
                mobs = WaveSpawner.spawnWave(level, owner.blockPosition().below(9), (int) (1.5 * owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).get()));
            }

            hasntSpawnedMobs = false;

            if (!mobs.isEmpty()) {
                mobs.removeIf(entity -> !entity.isAlive());
            }
        }


    }

    @Override
    protected void stop(ServerLevel level, AllSeerEntity owner, long gameTime) {
        super.stop(level, owner, gameTime);

        Brain<AllSeerEntity> brain = owner.getBrain();

        if (mobs.isEmpty() && !hasntSpawnedMobs) {
            if (owner.blockPosition().getY() < 25) {
                owner.moveTo(owner.blockPosition().getX(), owner.blockPosition().getY() + 1, owner.blockPosition().getZ());
            }
            owner.getBrain().setMemory(HolyHellMemoryModules.ENERGY.get(), 7 + owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).get());
            brain.eraseMemory(HolyHellMemoryModules.ATTACK_INDEX.get());
        }

    }
}
