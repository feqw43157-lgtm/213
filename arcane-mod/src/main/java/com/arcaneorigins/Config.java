package com.arcaneorigins;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue MAX_MANA = BUILDER
            .comment("Maximum mana a player can store.")
            .defineInRange("maxMana", 100, 1, 10000);

    public static final ModConfigSpec.IntValue MANA_REGEN_PER_SECOND = BUILDER
            .comment("Mana regenerated every second.")
            .defineInRange("manaRegenPerSecond", 1, 0, 100);

    public static final ModConfigSpec.IntValue FIREBALL_COST = BUILDER
            .comment("Mana cost of the arcane staff fireball.")
            .defineInRange("fireballCost", 10, 0, 1000);

    public static final ModConfigSpec.IntValue FROST_NOVA_COST = BUILDER
            .comment("Mana cost of the frost rune.")
            .defineInRange("frostNovaCost", 15, 0, 1000);

    public static final ModConfigSpec.IntValue CRYSTAL_RESTORE = BUILDER
            .comment("Mana restored by using a mana crystal.")
            .defineInRange("crystalRestore", 25, 1, 1000);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {
    }
}
