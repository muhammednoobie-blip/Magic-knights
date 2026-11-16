package net.mhodboss.magicknights.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    // Example config values - modify as needed
    public static final ModConfigSpec.BooleanValue ENABLE_DEBUG_LOGGING = BUILDER
            .comment("Enable debug logging for development")
            .define("enableDebugLogging", false);

    public static final ModConfigSpec.IntValue MANA_MULTIPLIER = BUILDER
            .comment("Global mana cost multiplier (percent)")
            .defineInRange("manaMultiplier", 100, 10, 500);

    public static final ModConfigSpec SPEC = BUILDER.build();
}