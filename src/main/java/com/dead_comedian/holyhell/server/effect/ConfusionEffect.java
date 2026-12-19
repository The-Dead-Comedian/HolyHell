package com.dead_comedian.holyhell.server.effect;

import com.dead_comedian.holyhell.ClientConfig;
import com.dead_comedian.holyhell.server.entity.ai.ConfusionAggroGoal;
import com.dead_comedian.holyhell.server.registries.HolyHellSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;


public class ConfusionEffect extends MobEffect {
    protected final RandomSource random = RandomSource.create();

    public ConfusionEffect(MobEffectCategory statusEffectCategory, int color) {
        super(statusEffectCategory, color);
    }

    @Override
    public void onEffectAdded(LivingEntity livingEntity, int amplifier) {
        super.onEffectAdded(livingEntity, amplifier);

        if (livingEntity instanceof Player) {
            livingEntity.level().playSound(null, livingEntity.blockPosition(), HolyHellSounds.FLASHBANG.get(), SoundSource.PLAYERS, 0.4F * ClientConfig.BOMB_SOUND.get().floatValue(), 1);
        }

        if (livingEntity instanceof Mob) {
            ((Mob) livingEntity).goalSelector.addGoal(2, new ConfusionAggroGoal((Mob) livingEntity));
        }
    }

}