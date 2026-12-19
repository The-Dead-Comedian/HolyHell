package com.dead_comedian.holyhell;

import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class CommonConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue ENABLE_COFFINS;
    public static final ModConfigSpec.DoubleValue FLASHBANG;

    static {
        BUILDER.push("features");
        ENABLE_COFFINS = BUILDER
                .comment("Enables coffins storing the players inventory, on death if activated. DISABLE if you have any other inventory saving mod like corpses or graves")
                .gameRestart()
                .define("enableCoffins", true);
        FLASHBANG = BUILDER
                .comment("Length of the white screen displayed by Blinding Bombs")
                .gameRestart()
                .defineInRange("flashbang", 1D,0.5D,3D);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
