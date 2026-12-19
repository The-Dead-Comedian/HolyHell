package com.dead_comedian.holyhell;

import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class ClientConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.DoubleValue RING_SIZE;
    public static final ModConfigSpec.DoubleValue RING_SOUND;
    public static final ModConfigSpec.DoubleValue SCREENSHAKE;
    public static final ModConfigSpec.DoubleValue BOMB_SOUND;

    static {
        BUILDER.push("features");

        RING_SIZE = BUILDER
                .comment("Choose the size of the model displayed when player has Divine Protection effect")
                .comment("This is a client config so only you will see it and will apply to you and other players as well")
                .gameRestart()
                .defineInRange("ring_size", 1D, 0D, 2D);

        SCREENSHAKE = BUILDER
                .comment("Choose the potency of screenshakes added by the mod")
                .gameRestart()
                .defineInRange("screenshake", 2D, 0D, 4D);

        RING_SOUND = BUILDER
                .comment("Choose the volume of the sound emitted by the Divine Protection effect")
                .gameRestart()
                .defineInRange("ring_sound", 1D, 0D, 1D);

        BOMB_SOUND = BUILDER
                .comment("Choose the volume of the sound emitted by the Blinding Bomb ")
                .gameRestart()
                .defineInRange("bomb_sound", 1D, 0D, 1D);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
