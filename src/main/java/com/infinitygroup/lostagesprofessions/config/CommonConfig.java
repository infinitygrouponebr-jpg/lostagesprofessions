package com.infinitygroup.lostagesprofessions.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class CommonConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLE_PROFESSION_SYSTEM = BUILDER.define("enableProfessionSystem", true);
    public static final ModConfigSpec.BooleanValue ENABLE_DEBUG_COMMANDS = BUILDER.define("enableDebugCommands", true);
    public static final ModConfigSpec.BooleanValue ENABLE_PROFESSION_TABLET = BUILDER.define("enableProfessionTablet", true);
    public static final ModConfigSpec.IntValue MAX_PROFESSION_LEVEL = BUILDER.defineInRange("maxProfessionLevel", 30, 1, 1000);
    public static final ModConfigSpec.IntValue XP_PER_LEVEL_BASE = BUILDER.defineInRange("xpPerLevelBase", 100, 1, Integer.MAX_VALUE);
    public static final ModConfigSpec.ConfigValue<String> STARTING_PROFESSION = BUILDER.define("startingProfession", "NONE");
    public static final ModConfigSpec SPEC = BUILDER.build();

    private CommonConfig() { }
}
