
package net.legacy.progression_reborn.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class PRConfig {

    public static final ForgeConfigSpec SPEC;

    // Generation
    public static final ForgeConfigSpec.BooleanValue MODIFIED_OVERWORLD_ORES;
    public static final ForgeConfigSpec.BooleanValue MODIFIED_NETHER_ORES;

    // Misc
    public static final ForgeConfigSpec.BooleanValue RETEXTURED_IRON_EQUIPMENT;

    // Integrations
    public static final ForgeConfigSpec.BooleanValue FARMERS_DELIGHT;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("generation");

        MODIFIED_OVERWORLD_ORES = builder
                .comment("Enable modified overworld ore generation resource pack.")
                .define("modified_overworld_ores", true);

        MODIFIED_NETHER_ORES = builder
                .comment("Enable modified nether ore generation resource pack.")
                .define("modified_nether_ores", true);

        builder.pop();

        builder.push("misc");

        RETEXTURED_IRON_EQUIPMENT = builder
                .comment("Enable retextured iron equipment resource pack.")
                .define("retextured_iron_equipment", true);

        builder.pop();

        builder.push("integrations");

        FARMERS_DELIGHT = builder
                .comment("Enable Farmer's Delight integration.")
                .define("farmers_delight", true);

        builder.pop();

        SPEC = builder.build();
    }
}
