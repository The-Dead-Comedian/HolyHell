package com.dead_comedian.holyhell.server.entity.ai.task.seer;

import com.dead_comedian.holyhell.server.entity.AllSeerEntity;
import com.dead_comedian.holyhell.server.entity.non_living.LightArrowEntity;
import com.dead_comedian.holyhell.server.registries.HolyHellEntities;
import com.dead_comedian.holyhell.server.registries.HolyHellMemoryModules;
import com.google.common.collect.ImmutableMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.player.Player;

import java.util.List;

import static com.dead_comedian.holyhell.server.registries.HolyHellMemoryModules.ARROWS_SUMMONED;

public class DesperationAttack extends Behavior<AllSeerEntity> {
    public DesperationAttack() {
        super(ImmutableMap.of(MemoryModuleType.NEAREST_PLAYERS, MemoryStatus.VALUE_PRESENT,
                HolyHellMemoryModules.ATTACK_INDEX.get(), MemoryStatus.VALUE_PRESENT,
                HolyHellMemoryModules.ENERGY.get(), MemoryStatus.VALUE_PRESENT));
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, AllSeerEntity owner) {

        return owner.getBrain().getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).isPresent() &&
                owner.getBrain().getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).get() == 3 && owner.isViolent();
    }

    private boolean spawned = false;

    @Override
    protected void start(ServerLevel level, AllSeerEntity owner, long gameTime) {
        super.start(level, owner, gameTime);
        spawned = false;
    }

    @Override
    protected boolean canStillUse(ServerLevel level, AllSeerEntity owner, long gameTime) {
        return true;
    }

    @Override
    protected void tick(ServerLevel level, AllSeerEntity owner, long gameTime) {
        super.tick(level, owner, gameTime);
        if (spawned) return;

        List<Player> players = owner.getBrain().getMemory(MemoryModuleType.NEAREST_PLAYERS).orElse(List.of());
        if (players.isEmpty()) return;

        int phase = owner.getBrain().getMemory(HolyHellMemoryModules.PHASE.get()).orElse(1);
        int beamCount = 4 * phase;
        double radius = 4.0;
        double waveOffset = Math.PI / beamCount;

        for (Player player : players) {
            for (int j = 0; j < beamCount; j++) {
                double angle = (Math.PI * 2 / beamCount) * j + waveOffset;
                LightArrowEntity beam = new LightArrowEntity(HolyHellEntities.LIGHT_ARROW.get(), level, player, angle, j);
                beam.moveTo(player.getX() + Math.cos(angle) * radius, player.getEyeY(),
                        player.getZ() + Math.sin(angle) * radius, 0, 0);
                level.addFreshEntity(beam);
            }
        }
        spawned = true;
    }

    @Override
    protected void stop(ServerLevel level, AllSeerEntity entity, long gameTime) {
        super.stop(level, entity, gameTime);

        Brain<AllSeerEntity> brain = entity.getBrain();

        if (brain.getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).isPresent() &&
                brain.getMemory(HolyHellMemoryModules.ATTACK_INDEX.get()).get() == 3 &&
                brain.getMemory(HolyHellMemoryModules.ENERGY.get()).isPresent()) {

            brain.eraseMemory(HolyHellMemoryModules.ATTACK_INDEX.get());
            brain.eraseMemory(HolyHellMemoryModules.ENERGY.get());

        }
    }
}
